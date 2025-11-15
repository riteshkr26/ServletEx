package org.example;

public class NotesServlet {

    /*
=======================================================
   SERVLET BASICS + TOMCAT NOTES (QUICK REVISION)
=======================================================

1) Web Application Introduction
-------------------------------
- WebApp = collection of servlets, JSP, HTML, CSS, JS.
- Runs on web servers (like Apache Tomcat).
- Needs deployment descriptor (web.xml) or annotations.

Q: What is a servlet?
A: A servlet is a Java class that handles HTTP requests and generates responses (usually HTML).

-------------------------------------------------------

2) Creating a Servlet Project
-----------------------------
- Create Maven/Gradle project.
- Add servlet dependency (javax.servlet-api).
- Write servlet by extending HttpServlet.
- Override doGet() / doPost().

Q: Why extend HttpServlet?
A: Because it provides default implementations for handling HTTP methods.

-------------------------------------------------------

3) Running Tomcat Server
------------------------
- Tomcat is a servlet container (implements Java Servlet spec).
- Can run:
  a) Standalone (deploy WAR into Tomcat/webapps).
  b) Embedded (use Tomcat API in Java main method).
- Port default = 8080.

Q: Difference between servlet container and web server?
A: Servlet container manages lifecycle of servlets, web server only serves static content.

-------------------------------------------------------

4) Servlet Mapping
------------------
- Maps a URL pattern to a servlet.
- Can be done in:
  a) web.xml
  b) Annotation: @WebServlet("/hello")
  c) Programmatically with Tomcat API

Example (programmatic):
Tomcat.addServlet(context, "HelloServlet", new HelloServlet());
context.addServletMappingDecoded("/hello", "HelloServlet");

Q: What happens if 2 servlets mapped to same URL?
A: Tomcat throws conflict error at startup.

-------------------------------------------------------

5) Responding to the Client
---------------------------
- Use HttpServletResponse object.
- res.setContentType("text/html");
- PrintWriter out = res.getWriter();
- out.println("<h1>Hello World</h1>");

Q: Why call setContentType()?
A: To tell browser how to interpret response (html, json, xml, etc.).

-------------------------------------------------------

6) Servlet Lifecycle (important for interviews)
-----------------------------------------------
a) init() → called once when servlet is created.
b) service() → called for every request, delegates to doGet/doPost.
c) destroy() → called before servlet is destroyed.

Q: Who creates and manages servlet lifecycle?
A: Servlet container (Tomcat).

-------------------------------------------------------

7) Example Flow
---------------
1. Client sends request → http://localhost:8080/hello
2. Tomcat receives request → finds mapped servlet.
3. Calls HelloServlet.doGet()
4. Servlet generates HTML response.
5. Tomcat sends response back to browser.

Q: What is DispatcherServlet in Spring vs normal Servlet?
A: DispatcherServlet is special front controller in Spring MVC.
   Normal servlet directly handles requests.

-------------------------------------------------------

8) Common Interview Questions
-----------------------------
Q: Difference between doGet() and doPost()?
A: doGet → request data in URL, limited length, cached, idempotent.
   doPost → request data in body, no length limit, secure for sensitive data.

Q: What is difference between forward() and sendRedirect()?
A: forward() → server-side, same request.
   sendRedirect() → client-side, new request, URL changes.

Q: Can servlet handle both GET and POST?
A: Yes, by overriding both doGet() and doPost().

Q: What is content type application/json used for?
A: To tell browser the response is JSON, not HTML.

=======================================================
END OF NOTES
=======================================================
*/

}
