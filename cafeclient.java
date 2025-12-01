import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.net.InetAddress;
import java.net.Socket;
import java.rmi.UnknownHostException;

public class cafeclient extends JFrame {
    //멤버변수
    int count = 0; //선택한 아이템 개수
    String show = "";
    //서버에게 주문내용을 쓰기
    DataOutputStream dos = null;
    int total=0;

    //생성자 (화면구성)
    public cafeclient () throws IOException {
        setTitle("메뉴 주문");

        BorderLayout b = new BorderLayout();
        setLayout(b);
        setBounds(0,0,625,650);

        // font
        Font font = new Font(Font.SANS_SERIF, Font.PLAIN, 18);
        Font font1 = new Font(Font.MONOSPACED, Font.BOLD, 22);
        Font font2 = new Font("", Font.BOLD, 12);


        //North
        Panel pNorth = new Panel(); //북쪽에 있는 메뉴들을 배치하는 작은 화면
        pNorth.setBackground(new Color(128,128,128));
        pNorth.setLayout(null);
        pNorth.setSize(600,450);


        String menu[] = {"아메리카노","카페라뗴","카푸치노", "에스프레소", "말차라떼","카모마일","콜드브루","아인슈페너"};
        int price[]= {5000, 6000,7000,6500, 9000, 4000,7000, 9800};
        JButton bt[]= new JButton[menu.length]; //객체주소를 저장할 객체배열
        JTextField suja[] = new JTextField[menu.length];
        Button minus[] = new Button[menu.length];
        Button plus[] = new Button[menu.length];
        JButton ok[] = new JButton[menu.length];
        JLabel l[] = new JLabel[menu.length];

        ImageIcon[] icon = new ImageIcon[menu.length];




        for (int i = 0; i < menu.length; i++){
            // 버튼객체 생성
            bt[i] = new JButton(menu[i]);
            if (i < 4) {
                bt[i].setBounds(25 + i * 150, 20, 100, 100);
            } else {
                bt[i].setBounds(25 + (i - 4) * 150, 240, 100, 100);
            }
            icon[i] = new ImageIcon("C:\\Temp\\cafekiosk\\src\\img\\img"+i + ".jpg");
            //이미지 저작권-> 포폴에서는 이미지 빼고

            bt[i].setIcon(icon[i]);

            // 선택한 개수만큼 숫자로 보여주기
            suja[i] = new JTextField("0");
            suja[i].setBackground(Color.white);
            suja[i].setEditable(false);
            suja[i].setBounds(bt[i].getX() + 30, bt[i].getY() + 130, 40, 20);
            suja[i].setHorizontalAlignment(SwingConstants.CENTER);

            //감소
            minus[i] = new Button("-");
            minus[i].setBounds(bt[i].getX(), suja[i].getY(), 20, 20);
            minus[i].setFont(font2);
            minus[i].setEnabled(false);

            // 증가
            plus[i] = new Button("+");
            plus[i].setBounds(bt[i].getX() + (100 - 20), suja[i].getY(), 20, 20);
            plus[i].setFont(font2);
            plus[i].setEnabled(false);

            // 가격
            l[i] = new JLabel(price[i] + "원");
            l[i].setBounds(bt[i].getX() + 20, suja[i].getY() - 25, 100, 20);

            //
            ok[i] = new JButton(menu[i]);
            ok[i].setBounds(bt[i].getX(), suja[i].getY() + 30, 100, 20);
            ok[i].setEnabled(false);

            pNorth.add(bt[i]);
            pNorth.add(suja[i]);
            pNorth.add(minus[i]);
            pNorth.add(plus[i]);
            pNorth.add(l[i]);
            pNorth.add(ok[i]);
        }
        //center
        JTextArea ta = new JTextArea("", 0, 0);
        ta.setText("품목"+" \t "+ " 가격 "+"\t"+ "개수"+ "\t"+ "총액\n");
        ta.setBackground(Color.white);
        ta.setEditable(false);
        ta.setFont(font);


        // lower
        Panel pSouth = new Panel();
        pSouth.setFont(font);
        pSouth.setBackground(new Color(128, 128,128));

        JButton bt1 = new JButton("계산");
        JButton bt2 = new JButton("초기화");
        JButton bt3 = new JButton("종료");
        pSouth.add(bt1);
        pSouth.add(bt2);
        pSouth.add(bt3);


        add(pNorth, BorderLayout.NORTH);
        add(new JScrollPane(ta), BorderLayout.CENTER);
        add(pSouth, BorderLayout.SOUTH);

        setResizable(false);
        setVisible(true);


        for (int i = 0; i < menu.length; i++) {
            int j = i;

            bt[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    minus[j].setEnabled(true);
                    plus[j].setEnabled(true);
                    bt[j].setEnabled(false);
                    ok[j].setEnabled(true);

                    count = 0;
                }
            });

            // "-"
            minus[i].addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    if (count > 0) {
                        count = count - 1;
                        suja[j].setText(count + "");
                        suja[j].setHorizontalAlignment(SwingConstants.CENTER);
                        ok[j].setEnabled(true);
                    } else {
                        minus[j].setEnabled(false);
                    }
                }
            });

            // "+"
            plus[i].addActionListener(new ActionListener() {

                @Override
                public void actionPerformed(ActionEvent e) {
                    count = count + 1;
                    suja[j].setText(count + "");
                    suja[j].setHorizontalAlignment(SwingConstants.CENTER);
                    ok[j].setEnabled(true);
                    if (count > 0) {
                        minus[j].setEnabled(true);
                    }
                }
            });


            ok[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    show = bt[j].getActionCommand();
                    ta.append(show+"\t"+price[j]+"\t"+count+"개\t"+price[j]*count+"\n");
                    total=total+price[j]*count;
                    ok[j].setEnabled(false);
                }
            });



        }



        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        }); // 윈도우 종료


        bt1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, ta.getText() + " 총액은 "+total+ "원입니다.");

                String msg = ta.getText(); // 텍스트 필드에 사용자가 입력한 문자열
                try {
                    dos.writeUTF(msg + "\n"); // 문자열 전송
                    dos.flush();
                } catch (IOException e1) {
                    e1.getMessage();
                }


                for (int i = 0; i < menu.length; i++) {
                    bt[i].setEnabled(true);
                    minus[i].setEnabled(false);
                    plus[i].setEnabled(false);
                    suja[i].setText("0");
                    total=0;
                    ta.setText("품목"+" \t "+ " 가격 "+"\t"+ "개수"+ "\t"+ "총액\n");

                }
            }
        });

        //이벤트처리
        bt2.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < menu.length; i++) {
                    bt[i].setEnabled(true);
                    minus[i].setEnabled(false);
                    plus[i].setEnabled(false);
                    suja[i].setText("0");
                    ta.setText("품목"+" \t "+ " 가격 "+"\t"+ "개수"+ "\t"+ "총액\n");
                    total=0;
                }
            }
        });


        //윈도우 종료

        bt3.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });


        connect_chating();

    }

    public cafeclient(GraphicsConfiguration gc) {
        super(gc);
    }

    public void connect_chating() throws IOException {
        Socket socket = null;
        try {
            //1.소켓 연결 (소켓 객체는 생성과 동시에 원격지로 접속 요청)
            //2.원격지 IP주소를 알리는 방법: InetAddress.getByName("localhost")로 url을 DNS서버에 전송하여 IP주소를 받는다.
            //3.클라이언트의 socket은 원격지정보(서버 정보)를 가짐
            socket = new Socket(InetAddress.getByName("localhost"), 50000);
            System.out.println("Server 접속 완료");

            //4. 클라이언트에서 서버쪽 데이타를 읽을 수 있는 환경 구축

            //5. 클라이언트에서 서버쪽에 데이타를 쓸 수 있는 환경 구축
            OutputStream os = socket.getOutputStream();
            BufferedOutputStream bos = new BufferedOutputStream(os);  // 속도향상필터 연결
            dos = new DataOutputStream(bos);         // 다양한 타입의 데이터읽기 필터 연결

        } catch (UnknownHostException e){
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }






    }

    public static void main(String[] args) throws IOException{
        cafeclient ham = new cafeclient();
    }
}