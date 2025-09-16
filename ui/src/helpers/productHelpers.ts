import type { Product, GolfClub } from '@/types/product.type'

export const appUrl = 'https://api.ags-golf.com'
export const hostUrl = `${appUrl}/api/products`

export async function getProductData() {
  try {
    const response = await fetch(hostUrl, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    })

    if (!response.ok) {
      throw new Error('Response to fetch product was not ok')
    }

    const data = await response.json()

    return data
  } catch (error) {
    console.error('Error fetching product data: ', error)
  }
}

export async function checkProductForId(productName: string): Promise<number | null> {
  const data = await getProductData()

  const input = productName.toLowerCase().trim()

  for (const item of data) {
    const name = item.productName?.toLowerCase().trim()
    if (input === name) return item.productId
  }

  return null
}

export async function saveProduct(endpoint: string, payload: object, productId: number | null) {
  const method = productId ? 'PUT' : 'POST'
  const requestUrl =
    method === 'PUT' ? `${hostUrl}/${endpoint}/${productId}` : `${hostUrl}/${endpoint}`

  const finalPayload = productId
    ? { ...payload, updateDate: new Date().toISOString(), productId }
    : { ...payload, createDate: new Date().toISOString(), updateDate: new Date().toISOString() }

  const response = await fetch(requestUrl, {
    method,
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(finalPayload),
    credentials: 'include',
  })

  if (!response.ok) throw new Error(`HTTP error! status: ${response.status}`)

  return response.status
}

export async function deleteProduct(productId: number) {
  if (productId !== null) {
    try {
      const requestUrl = `${hostUrl}/${productId}`
      const response = await fetch(requestUrl, {
        method: 'DELETE',
        headers: { 'Content-Type': 'application/json' },
        credentials: 'include',
      })
      return response.status
    } catch (error) {
      console.error('Error deleting: ', error)
    }
  }
}

export function capitalizedString(str: string | null | undefined): string {
  if (!str) return ''
  const trimmed = str.trim()
  if (trimmed.length === 0) return ''
  return trimmed.charAt(0).toUpperCase() + trimmed.slice(1).toLowerCase()
}

export function isGolfClub(product: Product): product is GolfClub {
  return (product as GolfClub).clubType !== undefined
}
