
package com.demo.filter;

import java.io.IOException;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI()
                .substring(req.getContextPath().length());

        resp.setHeader("Cache-Control",
                "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        boolean publicResource =
                path.equals("/") ||
                path.equals("/login") ||
                path.equals("/login.jsp") ||
                path.equals("/register") ||
                path.equals("/register.jsp") ||
                path.startsWith("/css/") ||
                path.startsWith("/js/") ||
                path.startsWith("/images/") ||
                path.startsWith("/assets/") ||
                path.equals("/favicon.ico");

        if (publicResource) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);

        if (session == null ||
            session.getAttribute("admin") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");

        if ("ADMIN".equals(role)) {

            if (path.equals("/dashboard") ||
                path.equals("/courses") ||
                path.equals("/logout")) {

                chain.doFilter(request, response);
                return;
            }

        } else if ("USER".equals(role)) {

            if (path.equals("/user-dashboard") ||
                path.equals("/logout")) {

                chain.doFilter(request, response);
                return;
            }
        }

        resp.sendError(HttpServletResponse.SC_FORBIDDEN,
                "You are not authorized to access this page.");
    }
}
