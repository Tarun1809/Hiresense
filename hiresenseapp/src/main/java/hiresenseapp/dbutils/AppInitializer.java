package hiresenseapp.dbutils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppInitializer implements ServletContextListener {
	@Override
	public void contextInitialized(ServletContextEvent sce) {
      ServletContext ctxt=sce.getServletContext();
      String dbUrl=ctxt.getInitParameter("dbUrl");
      String username=ctxt.getInitParameter("username");
      String password=ctxt.getInitParameter("password");
      DBConnection.openConnection(dbUrl, username, password);
      String appname=ctxt.getInitParameter("appname");
      ctxt.setAttribute("appName", appname);
      
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
       DBConnection.closeConnection();
	}

}
