import 'package:flutter/material.dart';

void main() {
  runApp(MyApp());
}

class MyApp extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: '서점 모바일 어플',
      theme: ThemeData(
        primarySwatch: Colors.blue,
      ),
      home: LoginPage(),
    );
  }
}

//로그인 화면
class LoginPage extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.white, 
      body: Center(
        child: SingleChildScrollView(
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              Container(
                width: 300,
                padding: EdgeInsets.all(20),
                decoration: BoxDecoration(
                  color: Color(0xFF535C7B), // 남색 배경(색상코드 0xFF535C7B)
                  borderRadius: BorderRadius.circular(20), //모서리
                ),
                child: Column(
                  children: [
                    SizedBox(height: 20),
                    
                    // 아이디
                    Container(
                      height: 50,
                      padding: EdgeInsets.symmetric(horizontal: 15), //여백
                      decoration: BoxDecoration(
                        color: Color(0xFFEFE8D8), // 베이지색 배경
                        borderRadius: BorderRadius.circular(10),
                      ),
          //글자입력받기
                      child: TextField(
                        decoration: InputDecoration(
                          hintText: "ID",
                          border: InputBorder.none, 
                          hintStyle: TextStyle(color: Colors.grey),
                        ),
                      ),
                    ),
                    
                    SizedBox(height: 10), 

                    // 비번
                    Container(
                      height: 50,
                      padding: EdgeInsets.symmetric(horizontal: 15),
                      decoration: BoxDecoration(
                        color: Color(0xFFEFE8D8),
                        borderRadius: BorderRadius.circular(10),
                      ),
                      child: TextField(
                        obscureText: true, //비밀번호적용
                        decoration: InputDecoration(
                          hintText: "PW",
                          border: InputBorder.none,
                          hintStyle: TextStyle(color: Colors.grey),
                        ),
                      ),
                    ),

                    SizedBox(height: 30),

                    // 로그인 버튼
                    Container(
                      width: double.infinity, // 가로 꽉 차게
                      height: 50,
                      child: ElevatedButton(
                        onPressed: () {
                          //로그인완료-> 메인 화면으로 이동
                          Navigator.push(
                            context,
                            MaterialPageRoute(builder: (context) => MainPage()),
                          );
                        },
                        style: ElevatedButton.styleFrom(
                          backgroundColor: Color(0xFF7D5A5A), // 로그인버튼
                          shape: RoundedRectangleBorder(
                            borderRadius: BorderRadius.circular(30),
                          ),
                        ),
                        child: Text("로그인", style: TextStyle(color: Colors.white, fontSize: 18)),
                      ),
                    ),

                    SizedBox(height: 30),

                    // 소셜 로그인(Row)
                    Row(
                      mainAxisAlignment: MainAxisAlignment.spaceEvenly,
                      children: [
                        //구글
                        Container(width: 30, height: 30, decoration:        
                          BoxDecoration(color: Colors.white, 
                                        shape: BoxShape.circle)),
                        // 카카오
                        Container(width: 30, height: 30, decoration:                BoxDecoration(color: Color(0xFFFEE500),                                                              shape: BoxShape.circle)),
                        // 네이버
                        Container(width: 30, height: 30, decoration:    BoxDecoration(color: Color(0xFF03C75A), shape: BoxShape.circle)),
                        // 기타
                        Container(width: 30, height: 30, decoration:    BoxDecoration(color: Color(0xFFEFE8D8), shape: BoxShape.circle)),
                      ],
                    )
                  ],
                ),
              ),

              SizedBox(height: 40),
              Text("로그인없이 둘러보기"),
              Icon(Icons.arrow_drop_down),
              SizedBox(height: 10),
              Icon(Icons.menu_book, size: 70, color: Color(0xFF535C7B)),
            ],
          ),
        ),
      ),
    );
  }
}

// 메인 화면
class MainPage extends StatelessWidget {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: Colors.white,
      appBar: AppBar(
        backgroundColor: Colors.white,
       
        
        // 메인로고(로그인화면으로 백)
        leading: IconButton(
          icon: Icon(Icons.menu_book, color: Color(0xFF535C7B)),
          onPressed: () {
            // pop: 현재 화면을 터뜨려서 없애면 밑에 있던 로그인 화면이 보인다?
            Navigator.pop(context); 
          },
        ),

        // 검색창->검색구현은 나중에
        title: Container(
          height: 35,
          decoration: BoxDecoration(
            color: Colors.grey[100],
            borderRadius: BorderRadius.circular(20),
            border: Border.all(color: Color(0xFF535C7B), width: 2),
          ),
          child: Row(
            children: [
              SizedBox(width: 10),
              Icon(Icons.arrow_drop_down, color: Color(0xFF535C7B)),
            ],
          ),
        ),
        actions: [
          Container(
            margin: EdgeInsets.only(right: 15),
            width: 35,
            height: 35,
            decoration: BoxDecoration(
              shape: BoxShape.circle,
              border: Border.all(color: Color(0xFF535C7B), width: 2),
            ),
          )
        ],
      ),
      body: SingleChildScrollView(
        child: Column(
          children: [
            Container(height: 50, color: Color(0xFF535C7B)),

            // 이달의 도서
            Container(
              margin: EdgeInsets.all(20), // 바깥 여백
              padding: EdgeInsets.all(20), // 안쪽 여백
              decoration: BoxDecoration(
                color: Color(0xFFEFE8D8), // 베이지색 배경
                borderRadius: BorderRadius.circular(15),
              ),
              child: Column(
                children: [
                  // 책 표지
                  Container(
                    width: 120,
                    height: 180,
                    color: Colors.white,
                    child: Icon(Icons.book, size: 50, color: Colors.grey),
                  ),
                  SizedBox(height: 10),
                  Text("이달의 도서", style: TextStyle(fontSize: 18, fontWeight: FontWeight.bold)),
                ],
              ),
            ),

            // 인기작가
            Container(
              width: double.infinity,
              color: Color(0xFF535C7B),
              padding: EdgeInsets.all(15),
              child: Text("인기작가", style: TextStyle(color: Colors.white, fontSize: 16)),
            ),

            SizedBox(height: 10),

            // 작가 목록
            GridView.count(
              shrinkWrap: true, 
              physics: NeverScrollableScrollPhysics(),
              crossAxisCount: 2, 
              padding: EdgeInsets.all(15),
              mainAxisSpacing: 15,
              crossAxisSpacing: 15,
              childAspectRatio: 1.5, 
              children: [
                // 작가 카드 1
                _makeAuthorCard(),
                // 작가 카드 2
                _makeAuthorCard(),
                // 작가 카드 3
                _makeAuthorCard(),
                // 작가 카드 4
                _makeAuthorCard(),
              ],
            ),
            SizedBox(height: 50),
          ],
        ),
      ),
    );
  }

 
  Widget _makeAuthorCard() {
    return Container(
      padding: EdgeInsets.all(10),
      decoration: BoxDecoration(
        color: Colors.grey[100],
        borderRadius: BorderRadius.circular(10),
      ),
      child: Row(
        children: [
          //프로필
          CircleAvatar(
            backgroundColor: Color(0xFF7D5A5A),
            radius: 25,
          ),
          SizedBox(width: 10),
          // 글씨들
          Column(
            mainAxisAlignment: MainAxisAlignment.center,
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text("작가명", style: TextStyle(fontWeight: FontWeight.bold)),
              Text("대표도서", style: TextStyle(fontSize: 12)),
              Container(width: 50, height: 1, color: Colors.grey, margin: EdgeInsets.symmetric(vertical: 2)),
              Container(width: 50, height: 1, color: Colors.grey),
            ],
          )
        ],
      ),
    );
  }
}