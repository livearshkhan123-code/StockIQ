import { NavLink } from "react-router-dom";

function Sidebar() {
  const menuItems = [
    { name: "Home", path: "/" },
    { name: "Stock Overview", path: "/overview" },
    { name: "Historical Data", path: "/historical" },
    { name: "Technical Indicators", path: "/indicators" },
    { name: "Company News", path: "/news" },
    { name:  "AI Analysis",path:"/Analysis"}
  ];

  return (
    <aside className="sidebar">
      <div className="brand">
        <h2>Stock<span>IQ</span></h2>
        <p>Market Intelligence</p>
      </div>

      <div className="menu-section">
        <p className="menu-heading">MENU</p>

        <nav>
          {menuItems.map((item) => (
            <NavLink
              key={item.path}
              to={item.path}
              end={item.path === "/"}
              className={({ isActive }) =>
                isActive ? "nav-link active" : "nav-link"
              }
            >
              {item.name}
            </NavLink>
          ))}
        </nav>
      </div>

      <div className="sidebar-footer">
        <p>StockIQ Platform</p>
        <span>Market Intelligence System</span>
      </div>
    </aside>
  );
}

export default Sidebar;
