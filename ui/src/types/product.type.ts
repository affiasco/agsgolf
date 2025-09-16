export interface Product {
  productId: number
  productName: string
  productDescription: string
  productPrice: number
  productStock: number
}

export interface GolfClub extends Product {
  clubType: string
  shaftType: string
  clubLength: number
  clubLoft: number
}

export interface Accessory extends Product {
  accessoryType: string
}
