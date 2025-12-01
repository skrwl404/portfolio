
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class cafeserver extends JFrame  {
    ServerSocket serversocket=null;
    DataInputStream dis;
    Receiver receiver = new Receiver();


    public cafeserver(){
        setTitle("주문 목록");
        setLayout(new BorderLayout());
        add(new JLabel("Order Checking List"), BorderLayout.NORTH);
        add(new JScrollPane(receiver), BorderLayout.CENTER);
        receiver.setBackground(Color.orange);

        setSize(500, 300);
        setVisible(true);
        receiver.setFocusable(false);
        connect_chating();
        Thread th = new Thread(receiver);
        th.start();

    }


    private class Receiver extends JTextArea implements Runnable{
        @Override
        public void run() {
            while (true) {
                String msg = null;
                try {
                    msg = dis.readUTF(); // 상대로부터 한 행의 문자열 받기
                } catch (IOException e) {
                    e.getMessage();
                }
                if(msg!=null)
                    append("\n"+ msg); // 받은 문자열을 JTextArea에 출력
                int pos = this.getText().length();
                setCaretPosition(pos); // caret 포지션을 가장 마지막으로 이동
            }
        }
    }


    public void connect_chating() {

        //1. ServerSocket 생성서버소켓(포트번호 50000)을 생성
        try {
            serversocket = new ServerSocket(50000);
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("Server---Client 접속 대기 중");
        try {
            //2. 서버쪽의 socket은 원격지정보(클라이언트 정보)를 가짐
            Socket socket = serversocket.accept();
            System.out.println("Client 연결 수락 !!!");
            //Client 정보를 가져오기
            System.out.println("Client 주소 : " + socket.getInetAddress() + ":" + socket.getPort());

            //3. 서버에서 클라이언트쪽 데이타를 읽을 수 있는 환경 구축
            InputStream is = socket.getInputStream();
            BufferedInputStream bis = new BufferedInputStream(is);  // 속도향상필터 연결
            dis = new DataInputStream(bis);         // 다양한 타입의 데이터읽기 필터 연결(데이터 읽기)


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        System.out.println("<<Server Side>>");
        new cafeserver();
    }
}
