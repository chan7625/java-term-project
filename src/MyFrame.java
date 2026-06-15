import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MyFrame extends JFrame {

    private int totalGold = 0;
    private JLabel goldLabel;

    public MyFrame() {
        setTitle("로스트아크 스케줄러");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ArrayList<Character> a = new ArrayList<Character>();
        a.add(new Character("울집강쥐꼬미", "브레이커", 1750.93));
        a.add(new Character("용맹한꼬미", "가디언나이트", 1720.00));
        a.add(new Character("찬이룡", "스트라이커", 1706.66));
        a.add(new Character("character4", "직업", 1700.00));
        a.add(new Character("character5", "직업", 1700.00));
        a.add(new Character("character6", "직업", 1700.00));

        Container MyFrame = getContentPane();
        MyFrame.setBackground(Color.BLACK);

        // BorderLayout과 GridLayout을 조합한 배치 방식 참고: https://yoo11052.tistory.com/45
        MyFrame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.DARK_GRAY);

        goldLabel = new JLabel("총 획득 골드: 0 G");
        goldLabel.setForeground(Color.WHITE);
        topPanel.add(goldLabel);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.BLACK);

        GridLayout grid = new GridLayout(2, 3);
        grid.setVgap(10);
        grid.setHgap(10);
        centerPanel.setLayout(grid);

        MyItemListener listener = new MyItemListener();

        JPanel charSlot1 = new JPanel();
        charSlot1.setBackground(Color.LIGHT_GRAY);
        charSlot1.setLayout(new GridLayout(5, 1));
        charSlot1.add(new JLabel(a.get(0).getName() + " (" + a.get(0).getjob() + ")"));
        JCheckBox cb1_1 = new JCheckBox("종막(하드)"); cb1_1.addItemListener(listener); charSlot1.add(cb1_1);
        JCheckBox cb1_2 = new JCheckBox("세르카(나이트메어)"); cb1_2.addItemListener(listener); charSlot1.add(cb1_2);
        JCheckBox cb1_3 = new JCheckBox("4막(하드)"); cb1_3.addItemListener(listener); charSlot1.add(cb1_3);
        JCheckBox cb1_4 = new JCheckBox("지평의 성당(3단계)"); cb1_4.addItemListener(listener); charSlot1.add(cb1_4);
        centerPanel.add(charSlot1);

        JPanel charSlot2 = new JPanel();
        charSlot2.setBackground(Color.LIGHT_GRAY);
        charSlot2.setLayout(new GridLayout(5, 1));
        charSlot2.add(new JLabel(a.get(1).getName() + " (" + a.get(1).getjob() + ")"));
        JCheckBox cb2_1 = new JCheckBox("종막(노말)"); cb2_1.addItemListener(listener); charSlot2.add(cb2_1);
        JCheckBox cb2_2 = new JCheckBox("세르카(노말)"); cb2_2.addItemListener(listener); charSlot2.add(cb2_2);
        JCheckBox cb2_3 = new JCheckBox("4막(하드)"); cb2_3.addItemListener(listener); charSlot2.add(cb2_3);
        JCheckBox cb2_4 = new JCheckBox("지평의 성당(2단계)"); cb2_4.addItemListener(listener); charSlot2.add(cb2_4);
        centerPanel.add(charSlot2);

        JPanel charSlot3 = new JPanel();
        charSlot3.setBackground(Color.LIGHT_GRAY);
        charSlot3.setLayout(new GridLayout(5, 1));
        charSlot3.add(new JLabel(a.get(2).getName() + " (" + a.get(2).getjob() + ")"));
        JCheckBox cb3_1 = new JCheckBox("종막(노말)"); cb3_1.addItemListener(listener); charSlot3.add(cb3_1);
        JCheckBox cb3_2 = new JCheckBox("세르카(노말)"); cb3_2.addItemListener(listener); charSlot3.add(cb3_2);
        JCheckBox cb3_3 = new JCheckBox("4막(노말)"); cb3_3.addItemListener(listener); charSlot3.add(cb3_3);
        JCheckBox cb3_4 = new JCheckBox("지평의 성당(1단계)"); cb3_4.addItemListener(listener); charSlot3.add(cb3_4);
        centerPanel.add(charSlot3);

        JPanel charSlot4 = new JPanel();
        charSlot4.setBackground(Color.LIGHT_GRAY);
        charSlot4.setLayout(new GridLayout(5, 1));
        charSlot4.add(new JLabel(a.get(3).getName() + " (" + a.get(3).getjob() + ")"));
        JCheckBox cb4_1 = new JCheckBox("종막(노말)"); cb4_1.addItemListener(listener); charSlot4.add(cb4_1);
        JCheckBox cb4_2 = new JCheckBox("세르카(노말)"); cb4_2.addItemListener(listener); charSlot4.add(cb4_2);
        JCheckBox cb4_3 = new JCheckBox("4막(노말)"); cb4_3.addItemListener(listener); charSlot4.add(cb4_3);
        JCheckBox cb4_4 = new JCheckBox("지평의 성당(1단계)"); cb4_4.addItemListener(listener); charSlot4.add(cb4_4);
        centerPanel.add(charSlot4);

        JPanel charSlot5 = new JPanel();
        charSlot5.setBackground(Color.LIGHT_GRAY);
        charSlot5.setLayout(new GridLayout(5, 1));
        charSlot5.add(new JLabel(a.get(4).getName() + " (" + a.get(4).getjob() + ")"));
        JCheckBox cb5_1 = new JCheckBox("종막(노말)"); cb5_1.addItemListener(listener); charSlot5.add(cb5_1);
        JCheckBox cb5_2 = new JCheckBox("세르카(노말)"); cb5_2.addItemListener(listener); charSlot5.add(cb5_2);
        JCheckBox cb5_3 = new JCheckBox("4막(노말)"); cb5_3.addItemListener(listener); charSlot5.add(cb5_3);
        JCheckBox cb5_4 = new JCheckBox("지평의 성당(1단계)"); cb5_4.addItemListener(listener); charSlot5.add(cb5_4);
        centerPanel.add(charSlot5);

        JPanel charSlot6 = new JPanel();
        charSlot6.setBackground(Color.LIGHT_GRAY);
        charSlot6.setLayout(new GridLayout(5, 1));
        charSlot6.add(new JLabel(a.get(5).getName() + " (" + a.get(5).getjob() + ")"));
        JCheckBox cb6_1 = new JCheckBox("종막(노말)"); cb6_1.addItemListener(listener); charSlot6.add(cb6_1);
        JCheckBox cb6_2 = new JCheckBox("세르카(노말)"); cb6_2.addItemListener(listener); charSlot6.add(cb6_2);
        JCheckBox cb6_3 = new JCheckBox("4막(노말)"); cb6_3.addItemListener(listener); charSlot6.add(cb6_3);
        JCheckBox cb6_4 = new JCheckBox("지평의 성당(1단계)"); cb6_4.addItemListener(listener); charSlot6.add(cb6_4);
        centerPanel.add(charSlot6);

        MyFrame.add(topPanel, BorderLayout.NORTH);
        MyFrame.add(centerPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    class MyItemListener implements ItemListener {
        public void itemStateChanged(ItemEvent e) {

            JCheckBox cb = (JCheckBox)e.getItem();
            String name = cb.getText();

            int gold = 0;

            if(name.equals("종막(노말)")) gold = 40000;
            else if(name.equals("종막(하드)")) gold = 52000;
            else if(name.equals("세르카(노말)")) gold = 35000;
            else if(name.equals("세르카(하드)")) gold = 44000;
            else if(name.equals("세르카(나이트메어)")) gold = 54000;
            else if(name.equals("4막(노말)")) gold = 33000;
            else if(name.equals("4막(하드)")) gold = 42000;
            else if(name.equals("지평의 성당(1단계)")) gold =30000;
            else if(name.equals("지평의 성당(2단계)")) gold = 40000;
            else if(name.equals("지평의 성당(3단계)")) gold = 50000;

            if(e.getStateChange() == ItemEvent.SELECTED) {
                totalGold = totalGold + gold;
            } else {
                totalGold = totalGold - gold;
            }
            goldLabel.setText("총 획득 골드: " + totalGold + " G");
        }
    }
}