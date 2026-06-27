import view.UserForm;

public class Main {
    public static void main(String[] args) {
        try {
            UserForm loginForm = new UserForm();
            loginForm.setVisible(true);
            System.out.println("Form berhasil dibuka");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}