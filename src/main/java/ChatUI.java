import javax.swing.*;
import java.awt.*;

public class ChatUI extends JFrame {
    JTextArea chatArea = new JTextArea();
    JTextField messageField = new JTextField();
    JButton sendButton = new JButton("Send");

    public ChatUI() {
        setTitle("Java Chat App");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea.setEditable(false);

        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(messageField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> {

            String message = messageField.getText();

            if (!message.isEmpty()) {
                chatArea.append("You: " + message + "\n");
                messageField.setText("");
            }

        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ChatUI();
    }
}
