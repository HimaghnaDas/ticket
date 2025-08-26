# Ticketing System Frontend

Next.js frontend application for the ticketing system.

## Setup

1. **Prerequisites**
   - Node.js 18+
   - npm or yarn

2. **Install Dependencies**
   ```bash
   npm install
   ```

3. **Environment Variables**
   ```bash
   cp .env.example .env.local
   # Edit .env.local with your API URL
   ```

4. **Run Development Server**
   ```bash
   npm run dev
   ```

5. **Access**
   - Application: http://localhost:3000

## Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run start` - Start production server
- `npm run lint` - Run ESLint
- `npm run type-check` - Run TypeScript check

## Features

- JWT Authentication with auto-refresh
- Role-based UI (User, Support Agent, Admin)
- Responsive design with Tailwind CSS
- Form validation with React Hook Form
- API integration with error handling
