<template>
  <div class="page">
    商品分类页面
    <el-tree
      :data="menus"
      :props="defaultProps"
      @node-click="handleNodeClick"
      :expand-on-click-node="false"
      show-checkbox
      node-key="catId"
      :default-expand-all="false"
      :default-expanded-keys="expandedKeys"
    >
      <span class="custom-tree-node" slot-scope="{ node, data }">
        <span>{{ node.label }}</span>
        <span>
          <el-button
            v-if="node.level < 3"
            type="text"
            size="mini"
            @click="() => append(data)" >
            新增
          </el-button>
          <el-button
            v-if="node.childNodes.length === 0"
            type="text"
            size="mini"
            @click="() => remove(node, data)">
            <span style="color:red">删除</span>
          </el-button>
           <el-button
            
            type="text"
            size="mini"
            @click="() => edit(node, data)" >
            <span style="color:grey">修改</span>
          </el-button>
        </span>
      </span>
    </el-tree>
    <el-dialog
  :title="dialogTitle"
  :visible.sync="dialogVisible"
  width="30%">

  <el-form :model="categoryForm">
    <el-form-item label="分类名称" >
      <el-input v-model="categoryForm.name" autocomplete="off"></el-input>
    </el-form-item>
   <el-form-item label="图标" >
      <el-input v-model="categoryForm.icon" autocomplete="off"></el-input>
    </el-form-item>
    <el-form-item label="计量单位" >
      <el-input v-model="categoryForm.productUnit" autocomplete="off"></el-input>
    </el-form-item>
  </el-form>
  <span slot="footer" class="dialog-footer">
    <el-button @click="dialogVisible = false">取 消</el-button>
    <el-button type="primary" @click="submitData">确 定</el-button>
  </span>
</el-dialog>
  </div>
</template>

<script>
export default {
  name: 'ComponentName',
  components: {},
  props: {},
  dialogType: '',
  data () {
    return {
      dialogTitle: '',
      categoryForm: {
        name: '',
        parentCid: 0,
        catLevel: 0,
        showStatus: 1,
        sort: 0,
        catId: 0,
        icon: '',
        productUnit: ''
      },
      menus: [],
      defaultProps: {
        children: 'children',
        label: 'name'
      },
      dataListLoading: false,
      dataListSelections: [],
      expandedKeys: [],
      dialogVisible: false
    }
  },
  methods: {
    handleNodeClick (data) {
      console.log(data)
    },
    getMenus () {
      this.dataListLoading = true
      this.$http({
        url: this.$http.adornUrl('/product/category/listTree'),
        method: 'get'
        // params: this.$http.adornParams({
        //   'page': this.pageIndex,
        //   'limit': this.pageSize,
        //   'roleName': this.dataForm.roleName
        // })
      }).then(({ data }) => {
        console.log(data.data)
        this.menus = data.data || []
      })
    },
    append (data) {
      console.log('append')
      this.dialogType = 'add'
      this.dialogTitle = '新增分类'
      this.dialogVisible = true
      this.categoryForm.parentCid = data.catId
      this.categoryForm.catLevel = data.catLevel * 1 + 1
    },
    edit (node, data) {
      console.log('edit')
      this.dialogType = 'edit'
      this.dialogTitle = '修改分类'
      this.dialogVisible = true
      this.categoryForm.parentCid = data.parentCid
      this.categoryForm.catLevel = data.catLevel
      this.categoryForm.name = data.name
      this.categoryForm.catId = data.catId
    },
    selectionChangeHandle (val) {
      this.dataListSelections = val
    },
    remove (node, data) {
      console.log('remove')
      var ids = data.catId ? [data.catId] : this.dataListSelections.map((item) => {
        return item.catId
      })
      var name = data.name ? [data.name] : this.dataListSelections.map((item) => {
        return item.name
      })
      this.$confirm(
        `确定对[${name.join(',')}]进行[${data.catId ? '删除' : '批量删除'}]操作?`,
        '提示',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }
      )
        .then(() => {
          this.$http({
            url: this.$http.adornUrl('/product/category/delete'),
            method: 'post',
            data: this.$http.adornData(ids, false)
          }).then(({ data }) => {
            if (data && data.code === 0) {
              this.$message({
                message: '删除成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.getMenus()
                  // 展开默认菜单
                  this.expandedKeys = [node.parent.data.catId]
                }
              })
            } else {
              this.$message.error(data.msg)
            }
          })
        })
        .catch(() => {})
    },
    handleClose (done) {
      this.$confirm('确认关闭？')
          .then(_ => {
            done()
          })
          .catch(_ => {})
    },
    submitData () {
      if (this.dialogType === 'add') {
        this.addCategory()
      } else if (this.dialogType === 'edit') {
        this.editCategory()
      }
    },
    editCategory () {
      var { catId, name, parentCid, catLevel, icon, productUnit } = this.categoryForm
      var data = {
        catId: catId,
        name: name,
        parentCid: parentCid,
        catLevel: catLevel,
        icon: icon,
        productUnit: productUnit
      }
      this.$http({
        url: this.$http.adornUrl('/product/category/update'),
        method: 'post',
        data: this.$http.adornData(data, false)
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.$message({
            message: '修改成功',
            type: 'success',
            duration: 500,
            onClose: () => {
              this.getMenus()
              this.dialogVisible = false
              // 展开默认菜单
              this.expandedKeys = [this.categoryForm.parentCid]
            }
          })
        } else {
          this.$message.error(data.msg)
        }
      })
    },
    addCategory () {
      this.$http({
        url: this.$http.adornUrl('/product/category/save'),
        method: 'post',
        data: this.$http.adornData(this.categoryForm, false)
      }).then(({ data }) => {
        if (data && data.code === 0) {
          this.$message({
            message: '新增成功',
            type: 'success',
            duration: 500,
            onClose: () => {
              this.getMenus()
              this.dialogVisible = false
              // 展开默认菜单
              this.expandedKeys = [this.categoryForm.parentCid]
            }
          })
        } else {
          this.$message.error(data.msg)
        }
      })
    }
  },
  created () {
    this.getMenus()
  }
}
</script>

<style scoped lang="scss"></style>
