
import { Outlet } from "react-router-dom";
import Sidebar from "./Sidebar";

function Layout() {
  return (
    <div className="app-layout">

      <Sidebar />

      <main className="main-content">
        <header className="top-header">
          <div>
            <h3>Stock Market Intelligence</h3>
            <p>Analyze your selected stocks</p>
          </div>

          <div className="header-status">
            Market Insights
          </div>
        </header>

        <section className="page-content">
          <Outlet />
        </section>
      </main>

    </div>
  );
}

export default Layout;
