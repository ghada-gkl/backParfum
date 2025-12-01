import { Mail, Phone, MapPin } from "lucide-react"

export default function Footer() {
  return (
    <footer className="bg-foreground text-background py-16">
      <div className="max-w-7xl mx-auto px-4">
        <div className="grid md:grid-cols-4 gap-8 mb-12">
          {/* Brand */}
          <div>
            <h3 className="text-2xl font-serif font-bold mb-4">ParfumElite</h3>
            <p className="text-background/70">
              Discover luxury fragrances crafted for those who appreciate elegance and sophistication.
            </p>
          </div>

          {/* Quick Links */}
          <div>
            <h4 className="font-bold mb-4">Shop</h4>
            <ul className="space-y-2 text-background/70">
              <li>
                <a href="#" className="hover:text-background transition">
                  All Fragrances
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  Best Sellers
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  New Arrivals
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  Gift Sets
                </a>
              </li>
            </ul>
          </div>

          {/* Support */}
          <div>
            <h4 className="font-bold mb-4">Support</h4>
            <ul className="space-y-2 text-background/70">
              <li>
                <a href="#" className="hover:text-background transition">
                  About Us
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  Contact
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  FAQ
                </a>
              </li>
              <li>
                <a href="#" className="hover:text-background transition">
                  Returns
                </a>
              </li>
            </ul>
          </div>

          {/* Contact */}
          <div>
            <h4 className="font-bold mb-4">Contact</h4>
            <div className="space-y-3 text-background/70">
              <div className="flex gap-2">
                <Mail className="w-5 h-5 flex-shrink-0" />
                <span>hello@parfumelite.com</span>
              </div>
              <div className="flex gap-2">
                <Phone className="w-5 h-5 flex-shrink-0" />
                <span>+1 (555) 123-4567</span>
              </div>
              <div className="flex gap-2">
                <MapPin className="w-5 h-5 flex-shrink-0" />
                <span>123 Luxury Ave, NY 10001</span>
              </div>
            </div>
          </div>
        </div>

        <div className="border-t border-background/20 pt-8 flex flex-col md:flex-row items-center justify-between text-background/70 text-sm">
          <p>&copy; 2025 ParfumElite. All rights reserved.</p>
          <div className="flex gap-6 mt-4 md:mt-0">
            <a href="#" className="hover:text-background transition">
              Privacy Policy
            </a>
            <a href="#" className="hover:text-background transition">
              Terms of Service
            </a>
            <a href="#" className="hover:text-background transition">
              Cookies
            </a>
          </div>
        </div>
      </div>
    </footer>
  )
}
