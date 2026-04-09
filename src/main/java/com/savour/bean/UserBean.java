package com.savour.bean;

import com.savour.dao.UserDAO;
import com.savour.model.User;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("userBean")
@SessionScoped
public class UserBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // --- Login form fields ---
    private String username;
    private String password;

    // --- Register form object ---
    private User newUser;

    // --- Session state ---
    private User currentUser;
    private String errorMessage;

    private final UserDAO userDAO = new UserDAO();

    @PostConstruct
    public void init() {
        newUser = new User();
    }

    // -------------------------------------------------------
    // LOGIN
    // -------------------------------------------------------

    /**
     * Authenticates the user. If successful, stores currentUser and
     * redirects to the home page. If not, sets an error message.
     */
    public String login() {
        User user = userDAO.authenticate(username, password);
        if (user != null) {
            currentUser = user;
            errorMessage = null;
            username = null;
            password = null;
            return "index?faces-redirect=true";
        } else {
            errorMessage = "Invalid username or password. Please try again.";
            return null;
        }
    }

    // -------------------------------------------------------
    // LOGOUT
    // -------------------------------------------------------

    /**
     * Clears the session and redirects to the home page.
     */
    public String logout() {
        currentUser = null;
        errorMessage = null;
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index?faces-redirect=true";
    }

    // -------------------------------------------------------
    // REGISTER
    // -------------------------------------------------------

    /**
     * Registers a new user. Checks for duplicate username first,
     * then inserts and redirects to the login page.
     */
    public String register() {
        // Check username is not already taken
        if (userDAO.findByUsername(newUser.getUsername()) != null) {
            errorMessage = "Username '" + newUser.getUsername() + "' is already taken. Please choose another.";
            return null;
        }
        // New users are never admins via self-registration
        newUser.setIsAdmin(false);
        userDAO.insert(newUser);
        // Reset form and redirect to login
        newUser = new User();
        errorMessage = null;
        return "login?faces-redirect=true";
    }

    // -------------------------------------------------------
    // HELPERS
    // -------------------------------------------------------

    /**
     * Used by the template navbar and admin page to check session state.
     * EL expression: #{userBean.loggedIn}
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    // -------------------------------------------------------
    // GETTERS & SETTERS
    // -------------------------------------------------------

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public User getNewUser() { return newUser; }
    public void setNewUser(User newUser) { this.newUser = newUser; }

    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User currentUser) { this.currentUser = currentUser; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
}
