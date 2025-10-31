import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InteractiveWebScraper {
    public static void main(String[] args) {
        // Main frame
        JFrame frame = new JFrame("Interactive Web Scraper");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        // Set a modern font
        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font resultFont = new Font("Consolas", Font.PLAIN, 14);

        // 🔹 Header
        JLabel header = new JLabel("Interactive Web Scraper", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.setOpaque(true);
        header.setBackground(new Color(30, 144, 255));
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 🔹 Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        inputPanel.setBackground(new Color(245, 248, 255));

        JLabel urlLabel = new JLabel(" Website URL:");
        urlLabel.setFont(labelFont);
        JTextField urlField = new JTextField("https://news.ycombinator.com/");
        urlField.setFont(inputFont);

        JLabel selectorLabel = new JLabel(" CSS Selector:");
        selectorLabel.setFont(labelFont);
        JTextField selectorField = new JTextField("a.titlelink");
        selectorField.setFont(inputFont);

        JButton scrapeButton = new JButton("🔍 Scrape Data");
        scrapeButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        scrapeButton.setBackground(new Color(30, 144, 255));
        scrapeButton.setForeground(Color.WHITE);
        scrapeButton.setFocusPainted(false);
        scrapeButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        inputPanel.add(urlLabel);
        inputPanel.add(urlField);
        inputPanel.add(selectorLabel);
        inputPanel.add(selectorField);
        inputPanel.add(new JLabel()); // empty filler
        inputPanel.add(scrapeButton);

        // 🔹 Results area
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(resultFont);
        resultArea.setBackground(new Color(250, 250, 250));
        resultArea.setForeground(new Color(40, 40, 40));
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder(" Extracted Results "));
        scrollPane.getViewport().setBackground(Color.WHITE);

        // 🔹 Button Action
        scrapeButton.addActionListener((ActionEvent e) -> {
            String url = urlField.getText();
            String selector = selectorField.getText();

            try {
                Document doc = Jsoup.connect(url)
                        .userAgent("Mozilla/5.0")
                        .get();

                Elements elements = doc.select(selector);

                if (elements.isEmpty()) {
                    resultArea.setText("⚠️ No elements found! Try another selector.");
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("===== Extracted Data =====\n\n");
                    int count = 1;
                    for (Element el : elements) {
                        sb.append(count++).append(". ").append(el.text()).append("\n");
                    }
                    resultArea.setText(sb.toString());
                }
            } catch (Exception ex) {
                resultArea.setText("❌ Error: " + ex.getMessage());
            }
        });

        // Add everything to frame
        frame.add(header, BorderLayout.NORTH);
        frame.add(inputPanel, BorderLayout.CENTER);
        frame.add(scrollPane, BorderLayout.SOUTH);

        // Show window in center
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
