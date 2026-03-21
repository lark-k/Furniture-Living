<template>
  <div>
    <el-button type="danger" @click="batchDelete()">批量删除</el-button>
    <el-tree :data="data" :props="defaultProps" show-checkbox="true"
             node-key="id"
             :expand-on-click-node="false"
             :default-expanded-keys=this.expandKey
             ref="categoryTree">
     <span class="custom-tree-node" slot-scope="{ node, data }">
        <span>{{ node.label }}</span>

        <span>
            <el-button
              type="text"
              size="mini"
              @click="() => edit(data)">
            Edit
          </el-button>

          <el-button v-if="data.catLevel <= 2"
                     type="text"
                     size="mini"
                     @click="() => append(data)">
            Append
          </el-button>

          <el-button v-if="data.childrenCategories.length == 0"
                     type="text"
                     size="mini"
                     @click="() => remove(node, data)">
            Delete
          </el-button>
        </span>
      </span>
    </el-tree>
    <el-dialog title="增加/更新分类信息" :visible.sync="dialogFormVisible">
      <el-form :model="categoryForm">
        <el-form-item label="分类名">
          <el-input v-model="categoryForm.name" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="图标">
          <el-input v-model="categoryForm.icon" autocomplete="off"></el-input>
        </el-form-item>
        <el-form-item label="单位">
          <el-input v-model="categoryForm.proUnit" autocomplete="off"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="addOrUpdate()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: "category",
  data() {
    return {
      data: [],
      expandKey: [],
      categoryType: "",   // 用于指明是更新操作还是增加操作
      dialogFormVisible: false,   // 是否显示增加家居分类的对话框
      categoryForm: {
        id: null,
        name: "",
        parentId: "",
        catLevel: "",
        isShow: 1,
        sort: 0,
        icon: "",
        proUnit: "",
        proCount: 0
      },
      defaultProps: {
        children: 'childrenCategories',
        label: 'name'
      }
    };
  },
  methods: {
    // 获取数据列表
    getDataList() {
      this.$http({
        // url: this.$http.adornUrl('/commodity/category/list'),
        // url: 'http://localhost:9090/commodity/category/list/tree',
        url: this.$http.adornUrl('/commodity/category/list/tree'),
        method: 'get',
      }).then(({data}) => {
        console.log("返回的data = ", data);
        this.data = data.data;
      })
    },
    batchDelete() {
      //批量删除
      // 通过引用获取树形控件对象，调用树形控件的方法获取被选中的选项
      var checkedNodes = this.$refs.categoryTree.getCheckedNodes();
      var ids = [];
      var names = [];
      for (let i = 0; i < checkedNodes.length; i++) {
        ids[i] = checkedNodes[i].id;
        names[i] = checkedNodes[i].name;
      }
      this.$confirm(`确定是否删除【${names}】分类？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 确认删除
        this.$http({
          // url: 'http://localhost:9090/commodity/category/delete',
          url: this.$http.adornUrl('/commodity/category/delete'),
          method: 'post',
          data: this.$http.adornData(ids, false)
        }).then(({data}) => {
          // 给出删除成功的提示信息
          console.log("data = ",data);
          if (data.code === 0) {
            this.$message({
              message: '删除成功',
              type: 'success'
            })
            // 刷新分类列表
            this.getDataList();
          }
        }).catch(() => {
            // 给出删除失败的提示信息
            this.$message({
              message: '删除失败',
              type: 'warning'
            })
          }
        )
      }).catch(() => {

      })
    },
    addOrUpdate() {
      // 判断是更新操作还是增加操作
      if (this.categoryType == "add") {
        this.addCategory();
      }
      if (this.categoryType == "update") {
        this.updateCategory();
      }
    },
    append(data) {
      this.categoryType = "add";      // 标记该对话框用于增加操作
      this.dialogFormVisible = true;    // 打开增加家居分类的对话框
      this.categoryForm.id = null;
      this.categoryForm.parentId = data.id;
      this.categoryForm.catLevel = data.catLevel * 1 + 1;
      this.categoryForm.isShow = 1;
      this.categoryForm.sort = 0;
      this.categoryForm.icon = "";
      this.categoryForm.proCount = 0;
      this.categoryForm.proUnit = "";
      this.categoryForm.name = "";
    },
    edit(data) {
      // 修改家居分类信息
      this.categoryType = "update";      // 标记该对话框用于更新操作
      this.$http({
        // 查询数据库拿到最新的信息，用于在修改家居分类信息时的信息回显
        // url: `http://localhost:9090/commodity/category/info/${data.id}`,
        url: this.$http.adornUrl(`/commodity/category/info/${data.id}`),
        method: 'get',
      }).then(({data}) => {
        console.log(data);
        // 更新家居分类对话框数据回显
        this.categoryForm.name = data.category.name;
        this.categoryForm.id = data.category.id;
        this.categoryForm.parentId = data.category.parentId;
        this.categoryForm.icon = data.category.icon;
        this.categoryForm.proUnit = data.category.proUnit;
      })
      this.dialogFormVisible = true;    // 打开增加家居分类的对话框
    },
    updateCategory() {
      // 对象解构，只将需要修改的数据以及分类id传给后端即可，如果全部传给后端则会导致一些默认值也会被同步修改
      var {id, name, icon, proUnit} = this.categoryForm;
      // 修改家居分类
      this.$http({
        // url: 'http://localhost:9090/commodity/category/update',
        url: this.$http.adornUrl(`/commodity/category/update`),
        method: 'post',
        data: {id, name, icon, proUnit}
      }).then(({data}) => {
        // 修改成功
        if (data && data.code === 0) {
          this.$message({
            message: '修改分类成功',
            type: 'success'
          })
          this.dialogFormVisible = false;   // 隐藏表单
          this.expandKey = [this.categoryForm.parentId];
          this.getDataList();
        }
      }).catch(() => {
        // 给出修改失败的提示信息
        this.$message({
          message: '修改分类失败',
          type: 'warning'
        })
      })
    },
    addCategory() {
      // 增加家居分类
      this.$http({
        // url: 'http://localhost:9090/commodity/category/save',
        url: this.$http.adornUrl(`/commodity/category/save`),
        method: 'post',
        data: this.categoryForm
      }).then(({data}) => {
        // 增加成功
        if (data && data.code === 0) {
          this.$message({
            message: '增加分类成功',
            type: 'success'
          })
          this.dialogFormVisible = false;   // 隐藏表单
          this.expandKey = [this.categoryForm.parentId];
          this.getDataList();
        }
      }).catch(() => {
        // 给出增加失败的提示信息
        this.$message({
          message: '增加分类失败',
          type: 'warning'
        })
      })
    },
    remove(node, data) {
      // 删除分类
      var deleteIds = [data.id];
      this.$confirm(`确定是否删除【${data.name}】这个分类？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
          // 确认删除
          this.$http({
            // url: 'http://localhost:9090/commodity/category/delete',
            url: this.$http.adornUrl(`/commodity/category/delete`),
            method: 'post',
            data: this.$http.adornData(deleteIds, false)
          }).then(({data}) => {
            // 给出删除成功的提示信息
            if (data && data.code === 0) {
              this.$message({
                message: '删除成功',
                type: 'success'
              })
              this.expandKey = [node.parent.data.id];
              // 刷新分类列表
              this.getDataList();
            }
          }).catch(() => {
              // 给出删除失败的提示信息
              this.$message({
                message: '删除失败',
                type: 'warning'
              })
            }
          )
        }
      ).catch(() => {
        // 取消删除
      })
    }
  },
  created() {
    this.getDataList();
  }
}
</script>

<style scoped>

</style>
