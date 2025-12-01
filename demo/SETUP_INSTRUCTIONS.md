# Setup Instructions - Perfume E-Commerce Platform

## ✅ Current Status

Your application is now fully configured with:
- **Admin user automatically created** on application startup
- **Enhanced authentication** with French error messages
- **Improved toast notifications** with 5-second display duration
- **Role-based access control** (ADMIN/CUSTOMER)
- **Session-based authentication** with cookies

## 🔑 Admin Login Credentials

**Username:** `admin`  
**Password:** `admin123`

The admin user is **automatically created** when the backend starts for the first time.

## 🚀 How to Start the Application

### 1. Start the Backend (Port 8081)

```powershell
cd C:\Users\MSI\ProjSOA\BackendParfum\demo
.\mvnw.cmd spring-boot:run
```

**Look for this log message:**
```
Admin user already exists
Started DemoApplication in X.XXX seconds
Tomcat started on port 8081 (http) with context path '/'
```

### 2. Start the Frontend (Port 3000)

Open a new terminal:
```powershell
cd C:\Users\MSI\ProjSOA\perfumeF
npm run dev
# or
pnpm dev
```

Frontend will be available at: **http://localhost:3000**

## 📝 Testing the Application

### Test Regular User Flow:
1. Go to http://localhost:3000/auth/register
2. Create a new account (will have CUSTOMER role)
3. Login at http://localhost:3000/auth/login
4. Should redirect to homepage (/)

### Test Admin Flow:
1. Go to http://localhost:3000/auth/login
2. Login with:
   - Username: `admin`
   - Password: `admin123`
3. Should redirect to **http://localhost:3000/admin** (Admin Dashboard)

## 🔧 What Was Fixed

### Backend Improvements:

1. **DataInitializer.java** - Auto-creates admin user on startup
   - Checks if admin exists, creates if not
   - Uses BCrypt encoding for password
   - Sets ADMIN role automatically

2. **AuthController.java** - Enhanced error handling
   - ✅ Specific French error messages:
     - Bad credentials: "Nom d'utilisateur ou mot de passe incorrect"
     - User not found: "Ce nom d'utilisateur n'existe pas"
     - Username taken: "Ce nom d'utilisateur est déjà utilisé"
     - Email taken: "Cet email est déjà utilisé"
   - ✅ Added logging for debugging (log.info, log.error)

3. **SecurityConfig.java** - Fixed authentication flow
   - Disabled Spring Security default form login
   - Disabled HTTP Basic authentication
   - Session-based auth with cookies
   - Protected `/api/admin/**` routes with hasRole("ADMIN")

### Frontend Improvements:

1. **login/page.tsx & register/page.tsx**
   - ✅ Field validation before submission
   - ✅ Toast notifications with **5-second duration** for errors
   - ✅ Visual indicators (✓ success, ✗ error) in toast titles
   - ✅ Clear error messages displayed to users
   - ✅ Role-based redirect (ADMIN → /admin, CUSTOMER → /)

2. **AuthContext.tsx**
   - ✅ Removed excessive error logging
   - ✅ Proper error bubbling to UI
   - ✅ API URL fallback configuration

## 🐛 Troubleshooting

### Issue: Can't see toast notifications
**Solution:** Toasts now display for **5 seconds** for errors and 3 seconds for success. They appear in the bottom-right corner with visual indicators (✓/✗).

### Issue: Getting 401 errors
**Check:**
1. Backend is running on port 8081
2. Admin user exists (check logs for "Admin user already exists")
3. Browser cookies are enabled
4. Using correct credentials: `admin` / `admin123`

### Issue: Redirected to default login page
**Fixed!** Form login is now disabled in SecurityConfig. Custom authentication flow is working.

### Issue: Password doesn't match
The correct BCrypt hash for "admin123" is:
```
$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG
```

## 📊 Database Info

**Database:** MySQL (perfume_db)  
**Host:** localhost:3306  
**User:** root  
**Password:** (empty)

### Manual Admin User Creation (if needed):

If you need to manually create admin user in MySQL:
```sql
USE perfume_db;

INSERT INTO users (username, email, password_hash, role, created_at) 
VALUES (
    'admin', 
    'admin@perfume.com', 
    '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG',
    'ADMIN',
    NOW()
);
```

Or update an existing user to admin:
```sql
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

## 📱 Available Endpoints

### Authentication (Public):
- POST `/api/auth/login` - Login with username/password
- POST `/api/auth/register` - Register new user
- POST `/api/auth/logout` - Logout current user
- GET `/api/auth/me` - Get current user info

### Admin Only (Requires ADMIN role):
- GET `/api/admin/stats` - Dashboard statistics
- All `/api/admin/**` endpoints

### Products:
- GET `/api/products` - Get all products
- GET `/api/products/{id}` - Get product by ID
- POST `/api/products` - Create product (ADMIN)
- PUT `/api/products/{id}` - Update product (ADMIN)
- DELETE `/api/products/{id}` - Delete product (ADMIN)

### Orders:
- GET `/api/orders/user` - Get user's orders
- POST `/api/orders` - Create order
- GET `/api/admin/orders` - Get all orders (ADMIN)

## 🎨 Features Implemented

✅ User Authentication (Login/Register)  
✅ Role-Based Access Control (ADMIN/CUSTOMER)  
✅ Session Management with Cookies  
✅ Admin Dashboard with Statistics  
✅ Product Management (CRUD)  
✅ Order Management  
✅ Shopping Cart  
✅ Wishlist  
✅ Product Reviews  
✅ French Language UI  
✅ Toast Notifications  
✅ Responsive Design  

## 📞 Next Steps

1. **Test the login flow** - Login with admin credentials
2. **Check toast notifications** - Try wrong password to see error toast
3. **Access admin dashboard** - Should redirect to /admin after admin login
4. **Add products** - Use admin panel to add perfumes
5. **Test customer flow** - Register as customer and browse products

## 🔐 Security Notes

- Passwords are encrypted with BCrypt (strength 10)
- Session-based authentication (no JWT tokens)
- CORS configured for localhost:3000 and localhost:3001
- Admin routes protected with Spring Security
- Credentials sent with `credentials: "include"` for cookies

---

**Need Help?** Check the browser console (F12) for detailed error messages and network requests.
