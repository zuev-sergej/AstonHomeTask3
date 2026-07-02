package Proxy;

// Контроль доступа к документу

public class DocumentProxy implements Document {
    private RealDocument document;
    private String role;

    public DocumentProxy(String role) {
        if (role == null) {
            throw new IllegalArgumentException("Role не может быть null");
        }

        this.document = new RealDocument();
        this.role = role;
    }

    @Override
    public void view() {
        if ("admin".equals(role)) {
            document.view();
        } else {
            System.out.println("Доступ запрещен");
        }
    }
}
