import authRoutes from "./auth.routes";

const adminRoutes = [
  ...authRoutes,
  
  {
    children: [
      {
        path: "/admin",
        element: "",
        children: [

        ]
      }
    ]
  }
]

export default adminRoutes;