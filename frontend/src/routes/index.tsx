import adminRoutes from "./admin/index.routes";
import { useRoutes } from "react-router-dom";
import clientRoutes from "./client/index.routes";

const AllRoutes = () => {
  const element = useRoutes([
    ...adminRoutes,
    ...clientRoutes
  ]);

  return element;
}

export default AllRoutes;