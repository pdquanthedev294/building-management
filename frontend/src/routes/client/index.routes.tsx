import authRoutes from "./auth.routes";

const clientRoutes = [
  ...authRoutes,
  
  {
    children: [
      {
        path: "/",
        element: "",
        children: [

        ]
      }
    ]
  }
]

export default clientRoutes;