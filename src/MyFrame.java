//스윙 프레임 만들기
import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {
    public MyFrame() {
        setTitle ("로스트아크 스케줄러");
        setSize (1200,800);

        Container MyFrame = getContentPane();
        MyFrame.setBackground(Color.BLACK);

        // BorderLayout로 컴포넌트 배치 후 GridLayout 이용하여 행과 열로 배치 (https://yoo11052.tistory.com/45)
        MyFrame.setLayout(new BorderLayout());

        setVisible(true);
    }
    public static void main(String[] args) {
        MyFrame frame = new MyFrame();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
