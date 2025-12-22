<template>
  <div>
    <h2>药品管理</h2>
    
    <!-- 查询表单 -->
    <el-form :model="queryParams" :inline="true" label-width="80px">
      <el-form-item label="药品名称">
        <el-input 
          v-model="queryParams.name" 
          placeholder="请输入药品名称" 
          @keyup.enter.native="handleQuery" 
          clearable
        />
      </el-form-item>
      
      <el-form-item label="生产厂家">
        <el-input 
          v-model="queryParams.manufacturer" 
          placeholder="请输入厂家" 
          @keyup.enter.native="handleQuery"
          clearable
        />
      </el-form-item>
      
      <el-form-item label="价格区间">
        <el-input-number 
          v-model="queryParams.price1" 
          placeholder="最低价" 
          :min="0" 
          :precision="2"
          style="width: 100px"
        />
        ~
        <el-input-number 
          v-model="queryParams.price2" 
          placeholder="最高价" 
          :min="0" 
          :precision="2"
          style="width: 100px"
        />
      </el-form-item>
      
      <el-form-item label="库存区间">
        <el-input-number 
          v-model="queryParams.stockMin" 
          placeholder="最小库存" 
          :min="0"
          style="width: 100px"
        />
        ~
        <el-input-number 
          v-model="queryParams.stockMax" 
          placeholder="最大库存" 
          :min="0"
          style="width: 100px"
        />
      </el-form-item>
      
      <el-form-item label="分类">
        <el-select 
          v-model="queryParams.catId" 
          placeholder="全部分类" 
          clearable
          style="width: 120px"
        >
          <el-option 
            v-for="cat in categories" 
            :key="cat.id" 
            :label="cat.name" 
            :value="cat.id" 
          />
        </el-select>
      </el-form-item>
      
      <el-form-item>
        <el-button type="primary" @click="handleQuery">查询</el-button>
        <el-button @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <div style="margin-bottom: 20px">
      <el-button type="danger" @click="handleDeleteBatch" :disabled="selectedIds.length === 0">
        批量删除 ({{ selectedIds.length }})
      </el-button>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增药品
      </el-button>
    </div>

    <!-- 数据表格 -->
    <el-table 
      :data="list" 
      v-loading="loading" 
      @selection-change="handleSelectionChange"
      stripe
      border
      style="width: 100%"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" prop="id" width="80" align="center" />
      <el-table-column label="药品名称" prop="name" min-width="120" />
      <el-table-column label="分类" prop="categoryName" width="100" />
      <el-table-column label="生产厂家" prop="manufacturer" min-width="150" />
      <el-table-column label="价格" prop="price" width="100" align="right">
        <template #default="scope">
          ¥{{ scope.row.price.toFixed(2) }}
        </template>
      </el-table-column>
      <el-table-column label="库存" prop="stock" width="100" align="center" />
      <el-table-column label="规格" prop="specification" width="120" />
      <el-table-column label="生产日期" prop="productionDate" width="120" align="center" />
      <el-table-column label="有效期" prop="expireDate" width="120" align="center" />
      <el-table-column label="操作" width="180" fixed="right" align="center">
        <template #default="scope">
          <el-button type="primary" size="small" @click="editDrug(scope.row)">编辑</el-button>
          <el-button type="danger" size="small" @click="deleteDrug(scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div style="margin-top: 20px; text-align: center;">
      <el-pagination
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :total="total"
        :page-sizes="[5, 10, 20, 50]"
        layout="total, sizes, prev, pager, next, jumper"
        @current-change="handlePageChange"
        @size-change="handleSizeChange"
      />
    </div>

    <!-- 新增/编辑对话框 -->
    <el-dialog 
      :title="titleOp" 
      v-model="visibleDialog" 
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form 
        :model="drug" 
        :rules="rules" 
        ref="drugFormRef"
        label-width="100px"
      >
        <el-form-item label="药品名称" prop="name">
          <el-input v-model="drug.name" placeholder="请输入药品名称" />
        </el-form-item>
        
        <el-form-item label="分类" prop="catId">
          <el-select v-model="drug.catId" placeholder="请选择分类" style="width: 100%">
            <el-option 
              v-for="cat in categories" 
              :key="cat.id" 
              :label="cat.name" 
              :value="cat.id" 
            />
          </el-select>
        </el-form-item>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="生产厂家" prop="manufacturer">
              <el-input v-model="drug.manufacturer" placeholder="请输入生产厂家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="价格" prop="price">
              <el-input-number 
                v-model="drug.price" 
                :min="0" 
                :precision="2"
                :controls="false"
                style="width: 100%"
                placeholder="请输入价格"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="库存" prop="stock">
              <el-input-number 
                v-model="drug.stock" 
                :min="0" 
                :controls="false"
                style="width: 100%"
                placeholder="请输入库存"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格" prop="specification">
              <el-input v-model="drug.specification" placeholder="如：0.25g*24粒" />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="生产日期" prop="productionDate">
              <el-date-picker 
                v-model="drug.productionDate" 
                type="date" 
                placeholder="选择生产日期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效期" prop="expireDate">
              <el-date-picker 
                v-model="drug.expireDate" 
                type="date" 
                placeholder="选择有效期"
                value-format="YYYY-MM-DD"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-form-item label="用法用量" prop="usageMethod">
          <el-input 
            v-model="drug.usageMethod" 
            type="textarea" 
            :rows="2" 
            placeholder="请输入用法用量"
          />
        </el-form-item>
        
        <el-form-item label="描述" prop="descp">
          <el-input 
            v-model="drug.descp" 
            type="textarea" 
            :rows="2" 
            placeholder="请输入药品描述"
          />
        </el-form-item>
        
        <el-form-item label="药品图片">
          <el-input 
            v-model="drug.photoUrl" 
            placeholder="图片路径（可通过上传获取）" 
          />
          <el-button type="primary" size="small" style="margin-top: 5px" @click="uploadPhoto">
            上传图片
          </el-button>
          <input 
            type="file" 
            ref="fileInputRef" 
            style="display: none" 
            accept="image/*" 
            @change="handleFileChange"
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="visibleDialog = false">取消</el-button>
          <el-button type="primary" @click="saveDrug" :loading="saveLoading">
            保存
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import axios from '../utils/request'

// 数据
const list = ref([])
const loading = ref(false)
const saveLoading = ref(false)
const total = ref(0)
const categories = ref([])
const selectedIds = ref([])

// 查询参数
const queryParams = ref({
  pageNum: 1,
  pageSize: 10,
  name: '',
  manufacturer: '',
  descp: '',
  catId: null,
  price1: null,
  price2: null,
  stockMin: null,
  stockMax: null
})

// 对话框相关
const visibleDialog = ref(false)
const titleOp = ref('新增药品')
const drug = ref({
  name: '',
  descp: '',
  manufacturer: '',
  price: null,
  stock: null,
  specification: '',
  usageMethod: '',
  productionDate: '',
  expireDate: '',
  photoUrl: '',
  catId: null
})

// 表单引用
const drugFormRef = ref()
const fileInputRef = ref()

// 验证规则
const rules = {
  name: [
    { required: true, message: '请输入药品名称', trigger: 'blur' }
  ],
  catId: [
    { required: true, message: '请选择药品分类', trigger: 'change' }
  ],
  manufacturer: [
    { required: true, message: '请输入生产厂家', trigger: 'blur' }
  ],
  price: [
    { required: true, message: '请输入价格', trigger: 'blur' },
    { type: 'number', min: 0, message: '价格不能为负数', trigger: 'blur' }
  ],
  stock: [
    { required: true, message: '请输入库存', trigger: 'blur' },
    { type: 'number', min: 0, message: '库存不能为负数', trigger: 'blur' }
  ]
}

// 获取药品列表
function getDrugList() {
  loading.value = true
  
  // 清理查询参数中的空值
  const params = { ...queryParams.value }
  Object.keys(params).forEach(key => {
    if (params[key] === '' || params[key] === null || params[key] === undefined) {
      params[key] = null
    }
  })
  
  axios.get('/drug', { params }).then(res => {
    if (res.data.code === 200) {
      list.value = res.data.rows
      total.value = res.data.total
    } else {
      ElMessage.error(res.data.msg || '获取药品列表失败')
    }
  }).catch(error => {
    console.error('获取药品列表失败:', error)
    ElMessage.error('获取药品列表失败')
  }).finally(() => {
    loading.value = false
  })
}

// 查询
function handleQuery() {
  queryParams.value.pageNum = 1
  getDrugList()
}

// 重置查询
function resetQuery() {
  queryParams.value = {
    pageNum: 1,
    pageSize: 10,
    name: '',
    manufacturer: '',
    descp: '',
    catId: null,
    price1: null,
    price2: null,
    stockMin: null,
    stockMax: null
  }
  getDrugList()
}

// 分页变化
function handlePageChange(page) {
  queryParams.value.pageNum = page
  getDrugList()
}

// 分页大小变化
function handleSizeChange(size) {
  queryParams.value.pageSize = size
  queryParams.value.pageNum = 1
  getDrugList()
}

// 选择变化
function handleSelectionChange(selection) {
  selectedIds.value = selection.map(item => item.id)
}

// 新增药品
function handleAdd() {
  drug.value = {
    name: '',
    descp: '',
    manufacturer: '',
    price: null,
    stock: null,
    specification: '',
    usageMethod: '',
    productionDate: '',
    expireDate: '',
    photoUrl: '',
    catId: null
  }
  titleOp.value = '新增药品'
  visibleDialog.value = true
  // 清除表单验证
  if (drugFormRef.value) {
    drugFormRef.value.clearValidate()
  }
}

// 编辑药品
function editDrug(row) {
  // 复制数据，避免直接修改原数据
  drug.value = { ...row }
  titleOp.value = '编辑药品'
  visibleDialog.value = true
  // 清除表单验证
  if (drugFormRef.value) {
    drugFormRef.value.clearValidate()
  }
}

// 保存药品
function saveDrug() {
  if (!drugFormRef.value) return
  
  drugFormRef.value.validate(valid => {
    if (!valid) {
      ElMessage.warning('请正确填写表单信息')
      return
    }
    
    saveLoading.value = true
    
    const isEdit = !!drug.value.id
    const method = isEdit ? 'put' : 'post'
    const url = '/drug'
    
    axios[method](url, drug.value).then(res => {
      if (res.data.code === 200) {
        ElMessage.success(isEdit ? '编辑成功' : '新增成功')
        visibleDialog.value = false
        getDrugList()
      } else {
        ElMessage.error(res.data.msg || '保存失败')
      }
    }).catch(error => {
      console.error('保存失败:', error)
      ElMessage.error('保存失败')
    }).finally(() => {
      saveLoading.value = false
    })
  })
}

// 删除药品
function deleteDrug(row) {
  const ids = Array.isArray(row.id) ? row.id : [row.id]
  const idsStr = ids.join(',')
  
  ElMessageBox.confirm(
    `确定删除选中的 ${ids.length} 个药品吗？`,
    '删除确认',
    {
      confirmButtonText: '删除',
      cancelButtonText: '取消',
      type: 'warning',
      dangerouslyUseHTMLString: true
    }
  ).then(() => {
    axios.delete(`/drug/${idsStr}`).then(res => {
      if (res.data.code === 200) {
        ElMessage.success('删除成功')
        getDrugList()
      } else {
        ElMessage.error(res.data.msg || '删除失败')
      }
    }).catch(error => {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    })
  })
}

// 批量删除
function handleDeleteBatch() {
  if (selectedIds.value.length === 0) {
    ElMessage.warning('请选择要删除的药品')
    return
  }
  
  deleteDrug({ id: selectedIds.value })
}

// 上传图片
function uploadPhoto() {
  if (fileInputRef.value) {
    fileInputRef.value.click()
  }
}

// 处理文件选择
function handleFileChange(event) {
  const file = event.target.files[0]
  if (!file) return
  
  // 验证文件类型
  if (!file.type.startsWith('image/')) {
    ElMessage.warning('请选择图片文件')
    return
  }
  
  // 验证文件大小（限制5MB）
  if (file.size > 5 * 1024 * 1024) {
    ElMessage.warning('图片大小不能超过5MB')
    return
  }
  
  const formData = new FormData()
  formData.append('file', file)
  
  axios.post('/drug/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  }).then(res => {
    if (res.data) {
      drug.value.photoUrl = res.data
      ElMessage.success('图片上传成功')
    }
  }).catch(error => {
    console.error('图片上传失败:', error)
    ElMessage.error('图片上传失败')
  }).finally(() => {
    // 清空文件输入
    event.target.value = ''
  })
}

// 初始化加载
onMounted(() => {
  getDrugList()
  
  // 加载分类数据
  axios.get('/category').then(res => {
    if (res.data.code === 200) {
      categories.value = res.data.rows
    }
  }).catch(error => {
    console.error('加载分类失败:', error)
  })
})
</script>

<style scoped>
.el-form-item {
  margin-bottom: 18px;
}

.el-table {
  margin-top: 20px;
}

.el-pagination {
  margin-top: 20px;
}
</style>