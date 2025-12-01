export default function Hero() {
  return (
    <section className="relative bg-gradient-to-br from-secondary via-background to-primary/10 py-20 md:py-32">
      <div className="max-w-7xl mx-auto px-4">
        <div className="grid md:grid-cols-2 gap-12 items-center">
          {/* Content */}
          <div className="space-y-8">
            <h1 className="text-5xl md:text-6xl font-serif font-bold text-foreground leading-tight">
              Discover Your Signature Scent
            </h1>
            <p className="text-lg text-muted-foreground leading-relaxed">
              Indulge in our carefully curated collection of luxury fragrances. Each bottle tells a story of elegance,
              sophistication, and timeless beauty.
            </p>
            <div className="flex gap-4">
              <button className="px-8 py-3 bg-primary text-primary-foreground font-bold hover:opacity-90 transition">
                Shop Now
              </button>
              <button className="px-8 py-3 border-2 border-primary text-primary font-bold hover:bg-primary/5 transition">
                Explore Collection
              </button>
            </div>
          </div>

          {/* Image */}
          <div className="relative h-96 md:h-full">
            <img
              src="/luxury-perfume-bottle-elegant.jpg"
              alt="Signature fragrance"
              className="w-full h-full object-cover rounded-lg"
            />
          </div>
        </div>
      </div>
    </section>
  )
}
