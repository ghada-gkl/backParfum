export interface ProductVariant {
  size: string
  price: number
  stock: number
  sku: string
}

export interface Product {
  id: string
  name: string
  brand: string
  description: string
  gender: string
  categoryId: number
  rating: number
  reviews: number
  image: string
  variants: ProductVariant[]
  bestseller?: boolean
}

export const PERFUME_PRODUCTS: Product[] = [
  {
    id: "1",
    name: "Chanel N°5",
    brand: "Chanel",
    description: "Icône intemporelle de la féminité",
    gender: "Femme",
    categoryId: 1,
    rating: 4.9,
    reviews: 524,
    image: "/chanel-n5-perfume-bottle-elegant-classic-luxury-fl.jpg",
    bestseller: true,
    variants: [
      { size: "50ml", price: 320, stock: 20, sku: "CHN5-50" },
      { size: "75ml", price: 380, stock: 15, sku: "CHN5-75" },
      { size: "100ml", price: 450, stock: 10, sku: "CHN5-100" },
    ],
  },
  {
    id: "2",
    name: "Dior Sauvage",
    brand: "Dior",
    description: "Parfum frais et audacieux pour hommes",
    gender: "Homme",
    categoryId: 2,
    rating: 4.8,
    reviews: 612,
    image: "/dior-sauvage-perfume-bottle-fresh-masculine-luxury.jpg",
    bestseller: true,
    variants: [
      { size: "50ml", price: 290, stock: 25, sku: "DIOS-50" },
      { size: "75ml", price: 340, stock: 20, sku: "DIOS-75" },
      { size: "100ml", price: 410, stock: 15, sku: "DIOS-100" },
    ],
  },
  {
    id: "3",
    name: "Lattafa Khamrah",
    brand: "Lattafa",
    description: "Mélange oriental et sucré, unisexe",
    gender: "Unisexe",
    categoryId: 3,
    rating: 4.7,
    reviews: 389,
    image: "/lattafa-khamrah-perfume-bottle-oriental-amber-luxu.jpg",
    bestseller: true,
    variants: [
      { size: "50ml", price: 160, stock: 30, sku: "LATK-50" },
      { size: "75ml", price: 190, stock: 25, sku: "LATK-75" },
      { size: "100ml", price: 220, stock: 20, sku: "LATK-100" },
    ],
  },
  {
    id: "4",
    name: "Versace Eros",
    brand: "Versace",
    description: "Parfum séduisant et énergique",
    gender: "Homme",
    categoryId: 2,
    rating: 4.8,
    reviews: 456,
    image: "/versace-eros-perfume-bottle-green-fresh-masculine-.jpg",
    bestseller: true,
    variants: [
      { size: "50ml", price: 270, stock: 20, sku: "VERS-50" },
      { size: "75ml", price: 320, stock: 15, sku: "VERS-75" },
      { size: "100ml", price: 380, stock: 10, sku: "VERS-100" },
    ],
  },
  {
    id: "5",
    name: "Yves Saint Laurent Libre",
    brand: "YSL",
    description: "Équilibre entre puissance et féminité",
    gender: "Femme",
    categoryId: 1,
    rating: 4.9,
    reviews: 578,
    image: "/yves-saint-laurent-libre-perfume-bottle-purple-flo.jpg",
    variants: [
      { size: "50ml", price: 300, stock: 25, sku: "YSLB-50" },
      { size: "75ml", price: 360, stock: 20, sku: "YSLB-75" },
      { size: "100ml", price: 420, stock: 15, sku: "YSLB-100" },
    ],
  },
  {
    id: "6",
    name: "Ajmal Aristocrat",
    brand: "Ajmal",
    description: "Fragrance orientale de luxe",
    gender: "Unisexe",
    categoryId: 3,
    rating: 4.6,
    reviews: 312,
    image: "/ajmal-aristocrat-perfume-bottle-gold-oriental-luxu.jpg",
    variants: [
      { size: "50ml", price: 200, stock: 20, sku: "AJMA-50" },
      { size: "75ml", price: 240, stock: 15, sku: "AJMA-75" },
      { size: "100ml", price: 280, stock: 10, sku: "AJMA-100" },
    ],
  },
  {
    id: "7",
    name: "Azalaï Jasmin de Tunis",
    brand: "Azalaï",
    description: "Parfum floral inspiré du jasmin tunisien",
    gender: "Femme",
    categoryId: 1,
    rating: 4.7,
    reviews: 298,
    image: "/azalai-jasmin-de-tunis-perfume-bottle-white-floral.jpg",
    variants: [
      { size: "50ml", price: 120, stock: 30, sku: "AZAJ-50" },
      { size: "75ml", price: 150, stock: 25, sku: "AZAJ-75" },
      { size: "100ml", price: 180, stock: 20, sku: "AZAJ-100" },
    ],
  },
  {
    id: "8",
    name: "Paco Rabanne One Million",
    brand: "Paco Rabanne",
    description: "Symbole du luxe et de la réussite",
    gender: "Homme",
    categoryId: 2,
    rating: 4.8,
    reviews: 445,
    image: "/paco-rabanne-one-million-perfume-bottle-gold-mascu.jpg",
    bestseller: true,
    variants: [
      { size: "50ml", price: 280, stock: 25, sku: "PACO-50" },
      { size: "75ml", price: 340, stock: 20, sku: "PACO-75" },
      { size: "100ml", price: 400, stock: 15, sku: "PACO-100" },
    ],
  },
  {
    id: "9",
    name: "Zara Red Temptation",
    brand: "Zara",
    description: "Parfum élégant et abordable",
    gender: "Femme",
    categoryId: 1,
    rating: 4.5,
    reviews: 234,
    image: "/zara-red-temptation-perfume-bottle-red-floral-luxu.jpg",
    variants: [
      { size: "50ml", price: 150, stock: 30, sku: "ZART-50" },
      { size: "75ml", price: 180, stock: 25, sku: "ZART-75" },
      { size: "100ml", price: 210, stock: 20, sku: "ZART-100" },
    ],
  },
  {
    id: "10",
    name: "Swiss Arabian Shaghaf Oud",
    brand: "Swiss Arabian",
    description: "Parfum oriental et boisé",
    gender: "Unisexe",
    categoryId: 3,
    rating: 4.8,
    reviews: 389,
    image: "/swiss-arabian-shaghaf-oud-perfume-bottle-brown-ori.jpg",
    variants: [
      { size: "50ml", price: 200, stock: 25, sku: "SWIS-50" },
      { size: "75ml", price: 250, stock: 20, sku: "SWIS-75" },
      { size: "100ml", price: 300, stock: 15, sku: "SWIS-100" },
    ],
  },
]

export const BEST_SELLERS = PERFUME_PRODUCTS.filter((p) => p.bestseller).slice(0, 4)
