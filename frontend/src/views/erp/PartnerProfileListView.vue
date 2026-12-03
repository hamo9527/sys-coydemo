<template>
  <div class="page-card">
    <div class="page-header">
      <h2>{{ title }}</h2>
      <el-button type="primary" @click="openCreate">新增{{ title }}</el-button>
    </div>
    <div class="toolbar">
      <el-input v-model="keyword" clearable placeholder="按编码、名称、联系人或电话搜索" @keyup.enter="loadRows" @clear="loadRows" />
      <el-button @click="loadRows">查询</el-button>
    </div>
    <el-table :data="rows" stripe v-loading="loading" empty-text="暂无档案">
      <el-table-column prop="code" label="编码" min-width="140" />
      <el-table-column prop="name" label="名称" min-width="180" />
      <el-table-column prop="contact" label="联系人" min-width="120" />
      <el-table-column prop="mobile" label="联系电话" min-width="140" />
      <el-table-column label="状态" width="90"><template #default="{ row }"><el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.status === 1 ? '启用' : '停用' }}</el-tag></template></el-table-column>
      <el-table-column label="操作" width="150" fixed="right"><template #default="{ row }"><el-button link type="primary" @click="openEdit(row)">编辑</el-button><el-button link type="danger" @click="removeRow(row)">删除</el-button></template></el-table-column>
    </el-table>
    <el-dialog v-model="dialogVisible" :title="editingId ? '编辑' + title : '新增' + title" width="520px">
      <el-form ref="formRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="档案编码" prop="code"><el-input v-model="form.code" maxlength="64" /></el-form-item>
        <el-form-item label="档案名称" prop="name"><el-input v-model="form.name" maxlength="128" /></el-form-item>
        <el-form-item label="联系人"><el-input v-model="form.contact" maxlength="64" /></el-form-item>
        <el-form-item label="联系电话"><el-input v-model="form.mobile" maxlength="32" /></el-form-item>
        <el-form-item label="状态"><el-radio-group v-model="form.status"><el-radio :value="1">启用</el-radio><el-radio :value="0">停用</el-radio></el-radio-group></el-form-item>
      </el-form>
      <template #footer><el-button @click="dialogVisible = false">取消</el-button><el-button type="primary" :loading="saving" @click="saveRow">保存</el-button></template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { computed, onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { FormInstance, FormRules } from 'element-plus'
import { createCustomer, createSupplier, deleteCustomer, deleteSupplier, listCustomers, listSuppliers, updateCustomer, updateSupplier } from '@/api/erp'
import type { PartnerProfileRequest, PartnerProfileView } from '@/types/erp'

const props = defineProps<{ profileType: 'supplier' | 'customer' }>()
const title = computed(() => props.profileType === 'supplier' ? '供应商档案' : '客户档案')
const rows = ref<PartnerProfileView[]>([])
const keyword = ref('')
const loading = ref(false)
const saving = ref(false)
const dialogVisible = ref(false)
const editingId = ref<string | number | null>(null)
const formRef = ref<FormInstance>()
const form = reactive<PartnerProfileRequest>({ code: '', name: '', contact: '', mobile: '', status: 1 })
const rules: FormRules = {
  code: [{ required: true, message: '请输入档案编码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入档案名称', trigger: 'blur' }],
}

async function loadRows() {
  loading.value = true
  try {
    rows.value = props.profileType === 'supplier'
      ? await listSuppliers(keyword.value.trim() || undefined)
      : await listCustomers(keyword.value.trim() || undefined)
  } finally { loading.value = false }
}

function openCreate() {
  editingId.value = null
  Object.assign(form, { code: '', name: '', contact: '', mobile: '', status: 1 })
  dialogVisible.value = true
}

function openEdit(row: PartnerProfileView) {
  editingId.value = row.id
  Object.assign(form, { code: row.code, name: row.name, contact: row.contact || '', mobile: row.mobile || '', status: row.status })
  dialogVisible.value = true
}

async function saveRow() {
  const valid = await formRef.value?.validate().catch(() => false)
  if (!valid) return
  saving.value = true
  try {
    const payload = { ...form }
    if (props.profileType === 'supplier') {
      if (editingId.value === null) await createSupplier(payload)
      else await updateSupplier(editingId.value, payload)
    } else if (editingId.value === null) await createCustomer(payload)
    else await updateCustomer(editingId.value, payload)
    ElMessage.success('保存成功')
    dialogVisible.value = false
    await loadRows()
  } finally { saving.value = false }
}

async function removeRow(row: PartnerProfileView) {
  try {
    await ElMessageBox.confirm('确定删除“' + row.name + '”吗？', '删除确认', { type: 'warning' })
  } catch {
    return
  }
  if (props.profileType === 'supplier') await deleteSupplier(row.id)
  else await deleteCustomer(row.id)
  ElMessage.success('删除成功')
  await loadRows()
}

onMounted(() => { void loadRows() })
</script>

<style scoped>
.toolbar { display: flex; gap: 8px; max-width: 520px; margin-bottom: 16px; }
.toolbar .el-input { flex: 1; }
</style>
