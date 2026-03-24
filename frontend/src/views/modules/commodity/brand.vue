<template>
  <div class="mod-config">
    <el-form :inline="true" :model="dataForm" @keyup.enter.native="getDataList()">
      <el-form-item>
        <el-input v-model="dataForm.key" placeholder="参数名" clearable></el-input>
      </el-form-item>
      <el-form-item>
        <el-button @click="getDataList()">查询</el-button>
        <el-button v-if="isAuth('commodity:brand:save')" type="primary" @click="addOrUpdateHandle()">新增</el-button>
        <el-button v-if="isAuth('commodity:brand:delete')" type="danger" @click="deleteHandle()"
                   :disabled="dataListSelections.length <= 0">批量删除
        </el-button>
      </el-form-item>
    </el-form>
    <el-table
      :data="dataList"
      border
      v-loading="dataListLoading"
      @selection-change="selectionChangeHandle"
      style="width: 100%;">
      <el-table-column
        type="selection"
        header-align="center"
        align="center"
        width="50">
      </el-table-column>
      <el-table-column
        prop="id"
        header-align="center"
        align="center"
        label="id">
      </el-table-column>
      <el-table-column
        prop="name"
        header-align="center"
        align="center"
        label="品牌名">
      </el-table-column>
      <el-table-column
        prop="logo"
        header-align="center"
        align="center"
        label="logo">
        <template slot-scope="scope">
          <img :src="scope.row.logo" width="80px">
        </template>
      </el-table-column>
      <el-table-column
        prop="description"
        header-align="center"
        align="center"
        label="说明">
      </el-table-column>
      <el-table-column
        prop="isshow"
        header-align="center"
        align="center"
        label="显示">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.isshow"
            active-color="#13ce66"
            inactive-color="#ff4949"
            :active-value="1"
            :inactive-value="0"
            @change="statusChange(scope.row)"
          >
          </el-switch>
        </template>
      </el-table-column>
      <el-table-column
        prop="firstLetter"
        header-align="center"
        align="center"
        label="检索首字母">
      </el-table-column>
      <el-table-column
        prop="sort"
        header-align="center"
        align="center"
        label="排序">
      </el-table-column>
      <el-table-column
        fixed="right"
        header-align="center"
        align="center"
        width="150"
        label="操作">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="categoryBrandRelation(scope.row.id)">关联</el-button>
          <el-button type="text" size="small" @click="addOrUpdateHandle(scope.row.id)">修改</el-button>
          <el-button type="text" size="small" @click="deleteHandle(scope.row.id,scope.row.name)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination
      @size-change="sizeChangeHandle"
      @current-change="currentChangeHandle"
      :current-page="pageIndex"
      :page-sizes="[10, 20, 50, 100]"
      :page-size="pageSize"
      :total="totalPage"
      layout="total, sizes, prev, pager, next, jumper">
    </el-pagination>
    <!-- 弹窗, 新增 / 修改 -->
    <add-or-update v-if="addOrUpdateVisible" ref="addOrUpdate" @refreshDataList="getDataList"></add-or-update>

    <!-- 品牌和分类关联的对话框-->
    <el-dialog title="关联分类" :visible.sync="cateRelationDialogVisible" width="30%">
      <el-popover placement="right-end" v-model="popCatelogSelectVisible">
        <!--
        <category-cascader :catelogPath.sync="catelogPath"></category-cascader>-->
        <!-- 这里我们加入分类的Cascader 级联选择器, 前面我们使用过-->
        <el-cascader
          v-model="cascadedCategoryId" :options="categorys" :props="props"></el-cascader>
        <div style="text-align: right; margin: 0">
          <el-button size="mini" type="text" @click="popCatelogSelectVisible = false">取 消</el-button>
          <el-button type="primary" size="mini" @click="addBrandCategoryRelation"> 确定</el-button>
        </div>
        <el-button slot="reference">新增关联</el-button>
      </el-popover>
      <el-table :data="cateRelationTableData" style="width: 100%">
        <el-table-column prop="id" label="#"></el-table-column>
        <el-table-column prop="brandName" label="品牌名"></el-table-column>
        <el-table-column prop="categoryName" label="分类名"></el-table-column>
        <el-table-column fixed="right" header-align="center" align="center" label="操作">
          <template slot-scope="scope">
            <el-button
              type="text"
              size="small"
              @click="deleteCateRelationHandle(scope.row.id,scope.row.brandId)">移除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
         <el-button @click="cateRelationDialogVisible = false">取 消</el-button>
        <el-button type="primary" @click="cateRelationDialogVisible = false"> 确 定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import AddOrUpdate from './brand-add-or-update'

export default {
  data() {
    return {
      cateRelationDialogVisible: false,
      cateRelationTableData: [],
      cascadedCategoryId: [],
      popCatelogSelectVisible: false,
      props: {        //显示返回的家居分类的哪些字段/信息
        value: "id",
        label: "name",
        children: "childrenCategories"
      },
      categorys: [], //所有的家居分类
      brandId: 0,
      dataForm: {
        key: ''
      },
      dataList: [],
      pageIndex: 1,
      pageSize: 10,
      totalPage: 0,
      dataListLoading: false,
      dataListSelections: [],
      addOrUpdateVisible: false
    }
  },
  components: {
    AddOrUpdate
  },
  activated() {
    this.getDataList()
  },
  methods: {
    deleteCateRelationHandle(relationId, brandId) {
      // todo 移除关联信息需要执行的方法
      this.$confirm(`确定删除该条关联信息吗？`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http({
          url: this.$http.adornUrl(`/commodity/categorybrandrelation/deleteByRelationId/${relationId}`),
          method: 'post',
        }).then(({data}) => {
          if (data.code === 0) {
            this.$message({
              message: '删除成功',
              type: 'success'
            });
            // 刷新关系数据
            this.showBrandCategoryRelation();
          } else {
            this.$message({
              message: '删除失败',
              type: 'warning',
            })
          }
        })
      })
    },
    showBrandCategoryRelation() {
      this.$http({
        url: this.$http.adornUrl(`/commodity/categorybrandrelation/showRelationByBrandId/${this.brandId}`),
        method: 'get',
      }).then(({data}) => {
        console.log("返回的data = ", data);
        this.cateRelationTableData = data.data;
      })
    },
    addBrandCategoryRelation() {
      // 点击增加关联按钮后执行的方法
      this.$http({
        // 将关联信息存库保存
        url: this.$http.adornUrl(`/commodity/categorybrandrelation/relation/save`),
        method: 'post',
        data: this.$http.adornData({
          categoryId: this.cascadedCategoryId[this.cascadedCategoryId.length - 1],
          brandId: this.brandId
        })
      }).then(({data}) => {
        // 刷新关系表
        this.showBrandCategoryRelation();
        // 增加关联信息后关闭小弹窗
        this.popCatelogSelectVisible = false;
      })
    },
    categoryBrandRelation(brandId) {
      // 前端点击关联后执行的方法：处理分类与品牌的关联信息
      this.brandId = brandId;
      // 查询该品牌的关系数据并显示
      this.showBrandCategoryRelation();
      this.cateRelationDialogVisible = true;  // 开启对话框
    },
    getCategorys() {
      // 获取商品分类树所有信息
      this.$http({
        // url: this.$http.adornUrl('/commodity/category/list'),
        // url: 'http://localhost:9090/commodity/category/list/tree',
        url: this.$http.adornUrl('/commodity/category/list/tree'),
        method: 'get',
      }).then(({data}) => {
        console.log("返回的data = ", data);
        this.categorys = data.data;
      })
    },
    statusChange(data) {
      // 当switch控件发生变化时更改后台isshow值
      var {id, isshow} = data;
      this.$http({
        // url: 'http://localhost:9090/commodity/brand/update',
        url: this.$http.adornUrl(`/commodity/brand/update/isshow`),
        method: 'post',
        data: {id, isshow}
      }).then(({data}) => {
        // 修改成功
        if (data && data.code === 0) {
          this.$message({
            message: '修改成功',
            type: 'success'
          })
        }
      }).catch(() => {
        // 给出修改失败的提示信息
        this.$message({
          message: '修改失败',
          type: 'warning'
        })
      })
    },
    // 获取数据列表
    getDataList() {
      this.dataListLoading = true
      this.$http({
        url: this.$http.adornUrl('/commodity/brand/list'),
        // url: 'http://localhost:9090/commodity/brand/list',
        method: 'get',
        params: this.$http.adornParams({
          'page': this.pageIndex,
          'limit': this.pageSize,
          'key': this.dataForm.key
        })
      }).then(({data}) => {
        if (data && data.code === 0) {
          this.dataList = data.page.list
          this.totalPage = data.page.totalCount
        } else {
          this.dataList = []
          this.totalPage = 0
        }
        this.dataListLoading = false
      })
    },
    // 每页数
    sizeChangeHandle(val) {
      this.pageSize = val
      this.pageIndex = 1
      this.getDataList()
    },
    // 当前页
    currentChangeHandle(val) {
      this.pageIndex = val
      this.getDataList()
    },
    // 多选
    selectionChangeHandle(val) {
      this.dataListSelections = val
    },
    // 新增 / 修改
    addOrUpdateHandle(id) {
      this.addOrUpdateVisible = true
      this.$nextTick(() => {
        this.$refs.addOrUpdate.init(id)
      })
    },
    // 删除
    deleteHandle(id, name) {
      var ids = id ? [id] : this.dataListSelections.map(item => {
        return item.id
      })
      var names = name ? [name] : this.dataListSelections.map(item => {
        return item.name;
      })
      this.$confirm(`确定对[name=${names.join(',')}]进行[${id ? '删除' : '批量删除'}]操作?`, '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http({
          url: this.$http.adornUrl('/commodity/brand/delete'),
          // url: 'http://localhost:9090/commodity/brand/delete',
          method: 'post',
          data: this.$http.adornData(ids, false)
        }).then(({data}) => {
          if (data && data.code === 0) {
            this.$message({
              message: '操作成功',
              type: 'success',
              duration: 1500,
              onClose: () => {
                this.getDataList()
              }
            })
          } else {
            this.$message.error(data.msg)
          }
        })
      })
    }
  },
  created() {
    this.getCategorys();
  }
}
</script>
