<template>
  <el-dialog
    :title="!dataForm.id ? '新增' : '修改'"
    :close-on-click-modal="false"
    :visible.sync="visible"
    @closed="dialogClose">
    <el-form :model="dataForm" :rules="dataRule" ref="dataForm" @keyup.enter.native="dataFormSubmit()"
             label-width="80px">
      <el-form-item label="组名" prop="name">
        <el-input v-model="dataForm.name" placeholder="组名"></el-input>
      </el-form-item>
      <el-form-item label="排序" prop="sort">
        <el-input v-model="dataForm.sort" placeholder="排序"></el-input>
      </el-form-item>
      <el-form-item label="说明" prop="description">
        <el-input v-model="dataForm.description" placeholder="说明"></el-input>
      </el-form-item>
      <el-form-item label="组图标" prop="icon">
        <el-input v-model="dataForm.icon" placeholder="组图标"></el-input>
      </el-form-item>
      <el-form-item label="所属分类id" prop="categoryId">
        <el-cascader
          v-model="cascaderCategoryId"
          :options="categorys"
          :props="props"
          placeholder="搜索"
          filterable
        ></el-cascader>
      </el-form-item>
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" @click="dataFormSubmit()">确定</el-button>
    </span>
  </el-dialog>
</template>

<script>
export default {
  data() {
    return {
      cascaderCategoryId: [],     //联级选择器选中的值
      categorys: [],              // 所有的分类数据
      props: {
        value: "id",      // 联级选择器选中的值从options的id中拿到
        label: "name",    // 联级选择器选中的标签名从options的name中拿到
        children: "childrenCategories"    // 联级选择器选中的下一级菜单数据从options的childrenCategories拿到
      },
      visible: false,
      dataForm: {
        id: 0,
        name: '',
        sort: '',
        description: '',
        icon: '',
        categoryId: 0       // 默认为0，否则表单校验不通过
      },
      dataRule: {
        name: [
          {required: true, message: '组名不能为空', trigger: 'blur'}
        ],
        sort: [
          {required: true, message: '排序不能为空', trigger: 'blur'}
        ],
        description: [
          {required: true, message: '说明不能为空', trigger: 'blur'}
        ],
        icon: [
          {required: true, message: '组图标不能为空', trigger: 'blur'}
        ],
        categoryId: [
          {required: true, message: '所属分类id不能为空', trigger: 'blur'}
        ]
      }
    }
  },
  methods: {
    dialogClose() {
      this.cascaderCategoryId = [];
    },
    //到服务端要所有的家居分类
    getCategorys() {
      this.$http({
        //如果启动了网关服务, 则url修改成走网关服务即可
        url: this.$http.adornUrl('/commodity/category/list/tree'),
        method: "get"
      }).then(({data}) => {
        this.categorys = data.data;
      });
    },
    init(id) {
      this.dataForm.id = id || 0
      this.visible = true
      this.$nextTick(() => {
        this.$refs['dataForm'].resetFields()
        if (this.dataForm.id) {
          this.$http({
            url: this.$http.adornUrl(`/commodity/attrgroup/info/${this.dataForm.id}`),
            method: 'get',
            params: this.$http.adornParams()
          }).then(({data}) => {
            if (data && data.code === 0) {
              this.dataForm.name = data.attrgroup.name
              this.dataForm.sort = data.attrgroup.sort
              this.dataForm.description = data.attrgroup.description
              this.dataForm.icon = data.attrgroup.icon
              this.dataForm.categoryId = data.attrgroup.categoryId
              this.cascaderCategoryId = data.attrgroup.cascaderCategoryId
            }
          })
        }
      })
    },
    // 表单提交
    dataFormSubmit() {
      this.$refs['dataForm'].validate((valid) => {
        if (valid) {
          this.$http({
            url: this.$http.adornUrl(`/commodity/attrgroup/${!this.dataForm.id ? 'save' : 'update'}`),
            method: 'post',
            data: this.$http.adornData({
              'id': this.dataForm.id || undefined,
              'name': this.dataForm.name,
              'sort': this.dataForm.sort,
              'description': this.dataForm.description,
              'icon': this.dataForm.icon,
              // 将联级选择器的最后一个的分类id（第三级分类）传给后端，用于将属性组绑定到该分类id下
              'categoryId': this.cascaderCategoryId[this.cascaderCategoryId.length - 1]
            })
          }).then(({data}) => {
            if (data && data.code === 0) {
              this.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.visible = false
                  this.$emit('refreshDataList')
                }
              })
            } else {
              this.$message.error(data.msg)
            }
          })
        }
      })
    }
  },
  created() {
    this.getCategorys();
  }
}
</script>
