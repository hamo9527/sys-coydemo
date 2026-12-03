import http from '@/utils/http'
import type { PageResult } from '@/types/api'
import type {
  CreateOutboundRequest,
  CreateProductRequest,
  CreatePurchaseRequest,
  InboundPurchaseRequest,
  PartnerProfileRequest,
  PartnerProfileView,
  OutboundView,
  ProductView,
  ProductImportRow,
  ProductImportResult,
  PurchaseView,
  StockView,
  StockCountView,
  StockCountItemRequest,
} from '@/types/erp'

export function listProducts(params: { keyword?: string; page?: number; size?: number }) {
  return http.get<PageResult<ProductView>>('/erp/products', { params })
}

export function getProduct(id: string | number) { return http.get<ProductView>(`/erp/products/${id}`) }
export function createProduct(data: CreateProductRequest) { return http.post<ProductView>('/erp/products', data) }
export function updateProduct(id: string | number, data: CreateProductRequest) { return http.put<ProductView>(`/erp/products/${id}`, data) }
export function deleteProduct(id: string | number) { return http.delete<void>(`/erp/products/${id}`) }
export function importProducts(rows: ProductImportRow[]) { return http.post<ProductImportResult>('/erp/products/imports', rows) }
export function downloadProductExcelTemplate() { return http.get<Blob>('/erp/products/imports/excel/template', { responseType: 'blob' }) }
export function previewProductsExcel(file: File) {
  const data = new FormData()
  data.append('file', file)
  return http.post<ProductImportRow[]>('/erp/products/imports/excel/preview', data)
}
export function listColorCodeSuggestions(productId: string | number, keyword = '') {
  return http.get<string[]>('/erp/stocks/color-codes/suggestions', { params: { productId, keyword } })
}
export function listStocks(params: { warehouseId?: string | number; productId?: string | number; page?: number; size?: number }) {
  return http.get<PageResult<StockView>>('/erp/stocks', { params })
}
export function listPurchases(params: { page?: number; size?: number }) { return http.get<PageResult<PurchaseView>>('/erp/purchases', { params }) }
export function getPurchase(id: string | number) { return http.get<PurchaseView>(`/erp/purchases/${id}`) }
export function createPurchase(data: CreatePurchaseRequest) { return http.post<PurchaseView>('/erp/purchases', data) }
export function inboundPurchase(id: string | number, data: InboundPurchaseRequest) { return http.post<PurchaseView>(`/erp/purchases/${id}/inbounds`, data) }
export function listOutbounds(params: { page?: number; size?: number }) { return http.get<PageResult<OutboundView>>('/erp/outbounds', { params }) }
export function getOutbound(id: string | number) { return http.get<OutboundView>(`/erp/outbounds/${id}`) }
export function createOutbound(data: CreateOutboundRequest) { return http.post<OutboundView>('/erp/outbounds', data) }
export function confirmOutbound(id: string | number) { return http.post<OutboundView>(`/erp/outbounds/${id}/confirmations`) }

import type { WarehouseView, WarehouseRequest, ColorView, ColorRequest, ProductColorMode } from '@/types/erp'
export function listWarehouses(params: { keyword?: string; status?: number }) { return http.get<WarehouseView[]>('/erp/warehouses', { params }) }
export function createWarehouse(data: WarehouseRequest) { return http.post<WarehouseView>('/erp/warehouses', data) }
export function updateWarehouse(id: string | number, data: WarehouseRequest) { return http.put<WarehouseView>(`/erp/warehouses/${id}`, data) }
export function deleteWarehouse(id: string | number) { return http.delete<void>(`/erp/warehouses/${id}`) }
export function listColors(keyword?: string) { return http.get<ColorView[]>('/erp/colors', { params: { keyword } }) }
export function createColor(data: ColorRequest) { return http.post<ColorView>('/erp/colors', data) }
export function updateProductColorMode(id: string | number, data: Omit<ProductColorMode, 'productId'>) { return http.put<ProductColorMode>(`/erp/products/${id}/color-management`, data) }
export function getProductColorMode(id: string | number) { return http.get<ProductColorMode>(`/erp/products/${id}/color-management`) }
export function listProductColors(id: string | number) { return http.get<ColorView[]>(`/erp/products/${id}/colors`) }
export function bindProductColor(id: string | number, colorId: string | number) { return http.post<void>(`/erp/products/${id}/colors/${colorId}`) }
export function unbindProductColor(id: string | number, colorId: string | number) { return http.delete<void>(`/erp/products/${id}/colors/${colorId}`) }
export function updateColor(id: string | number, data: ColorRequest) { return http.put<ColorView>(`/erp/colors/${id}`, data) }
export function deleteColor(id: string | number) { return http.delete<void>(`/erp/colors/${id}`) }

export function listStockCounts(params: { page?: number; size?: number }) {
  return http.get<PageResult<StockCountView>>('/erp/stock-counts', { params })
}
export function getStockCount(id: string | number) { return http.get<StockCountView>(`/erp/stock-counts/${id}`) }
export function createStockCount(data: { warehouseId: string | number; billDate: string; remark?: string }) {
  return http.post<StockCountView>('/erp/stock-counts', data)
}
export function updateStockCount(id: string | number, data: { items: StockCountItemRequest[] }) {
  return http.put<StockCountView>(`/erp/stock-counts/${id}`, data)
}
export function confirmStockCount(id: string | number) {
  return http.post<StockCountView>(`/erp/stock-counts/${id}/confirmations`)
}


export function listSuppliers(keyword?: string) { return http.get<PartnerProfileView[]>('/erp/suppliers', { params: { keyword } }) }
export function createSupplier(data: PartnerProfileRequest) { return http.post<PartnerProfileView>('/erp/suppliers', data) }
export function updateSupplier(id: string | number, data: PartnerProfileRequest) { return http.put<PartnerProfileView>('/erp/suppliers/' + id, data) }
export function deleteSupplier(id: string | number) { return http.delete<void>('/erp/suppliers/' + id) }
export function listCustomers(keyword?: string) { return http.get<PartnerProfileView[]>('/erp/customers', { params: { keyword } }) }
export function createCustomer(data: PartnerProfileRequest) { return http.post<PartnerProfileView>('/erp/customers', data) }
export function updateCustomer(id: string | number, data: PartnerProfileRequest) { return http.put<PartnerProfileView>('/erp/customers/' + id, data) }
export function deleteCustomer(id: string | number) { return http.delete<void>('/erp/customers/' + id) }
