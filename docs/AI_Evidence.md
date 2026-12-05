HỒ SƠ MINH CHỨNG SỬ DỤNG AI (Y6) – DỰ ÁN REDZONESYSTEM

Thông tin chung

Dự án kiểm thử: RedZoneSystem (Hệ thống quản lý phòng game – Cyber Portal)

Kho mã nguồn (GitHub): https://github.com/Junna727-fgo/RedZoneSystem (Nhánh thực hiện: test)

Môi trường kỹ thuật: Java 17 (Microsoft JDK 17.0.20.1), Maven, Apache Tomcat 10.1.61 (http://localhost:8080), SQL Server (CSDL QUAN_LY_PHONG_GAME), IntelliJ IDEA 2026.3, Google Chrome 158

Công cụ kiểm thử: JUnit 5 (5.10.2), Mockito (5.11.0), TestNG (7.10.2), Selenium WebDriver (4.25.0), Extent Reports (5.1.2), Maven Surefire Plugin (3.2.5), GitHub Actions

Kết quả tổng hợp: 29 / 29 Test Cases PASS (100%) gồm 18 Unit/Servlet/Filter Test (JUnit 5 + Mockito) và 11 UI Automation Test (Selenium + TestNG + POM)

GIAI ĐOẠN 1: Thiết kế Test Plan & Test Case (Y2)

1.1. Prompt sử dụng với AI

"Phân tích mã nguồn dự án web Java Servlet/JSP RedZoneSystem (gồm xác thực LoginServlet, RegisterServlet, AuthFilter, PasswordUtil và các màn hình quản trị). Hãy lập Test Plan và thiết kế bộ Test Case chi tiết gồm phân hoạch tương đương, giá trị biên (đặc biệt điều kiện số dư Member), kiểm thử bảo mật phân quyền và luồng CRUD giao diện để xuất sang Excel."

1.2. Đầu ra ban đầu của AI vs. Quá trình đối chiếu và chỉnh sửa thực tế

AI hỗ trợ xây dựng nhanh cấu trúc chuẩn gồm 4 sheet (Tổng quan & Test Plan, Test Cases, Nhật ký Debug & AI, Hướng dẫn AI) và bộ 29 kịch bản kiểm thử. Tuy nhiên, sau khi đối chiếu trực tiếp với mã nguồn thực tế trên nhánh test và CSDL SQL Server, sinh viên đã phát hiện và chủ động điều chỉnh các điểm sau:

Hạng mục

Nội dung AI đề xuất ban đầu

Điều chỉnh thực tế của sinh viên

Lý do chỉnh sửa

Module CRUD (Y4)

Quản lý Dịch vụ (DichVuPage, /admin/dich-vu, #tab-monle)

Chuyển sang Quản lý Kho Game (GamePage, /admin/games, game_list.jsp, AdminGameController)

Nhánh test thực tế sử dụng module Kho Game, không triển khai giao diện #tab-monle.

Đường dẫn chạy Web

http://localhost:8080/RedZoneSystem

http://localhost:8080

SmartTomcat deploy ứng dụng tại context root / (ROOT.xml).

Tài khoản Member

member01 / 123456

member1 / 123456

Khớp đúng tài khoản Member đang hoạt động trong CSDL QUAN_LY_PHONG_GAME.

Ánh xạ truy vết

Chỉ có mã Test Case chung

Bổ sung cột Class & Method Test ánh xạ 1-1 tới đúng hàm Java

Đảm bảo khả năng truy vết trực tiếp giữa file Excel (docs/RedZone_TestCases.xlsx) và mã nguồn test.

Trạng thái thực thi

Đánh dấu đồng loạt

Chỉ chuyển PASS từng phần sau khi chạy thực tế (6 Smoke -> 18 JUnit -> 5 Regression)

Đảm bảo trung thực kết quả kiểm thử ở từng mốc.

1.3. Sản phẩm đầu ra

File docs/RedZone_TestCases.xlsx gồm 29 test case bao phủ đầy đủ 5 nhóm nghiệp vụ:

PasswordUtil (3 cases): UTIL-001 đến UTIL-003 (SHA-256, đầu vào null, chuỗi rỗng & ký tự đặc biệt).

AuthFilter (5 cases): FLT-001 đến FLT-005 (đường dẫn công khai, chưa đăng nhập, truy cập trái quyền Member/Admin/IT, header Cache-Control).

LoginServlet & RegisterServlet (8 cases): CTRL-LOG-001 đến CTRL-LOG-006 (bao gồm giá trị biên số dư Member 167đ vs 166đ, Cookie Remember Me 7 ngày HttpOnly, sai mật khẩu) và CTRL-REG-001 đến CTRL-REG-002.

AdminGameController (2 cases): CTRL-GAME-001, CTRL-GAME-002 (thêm và xóa game).

UI Selenium Auth & CRUD Kho Game (11 cases): UI-LOG-001..004, UI-REG-001..003, UI-CRUD-001..004 (phân nhóm smoke và regression).

GIAI ĐOẠN 2: Viết Page Object Model (POM) & Test Script (Y3, Y4)

2.1. Prompt sử dụng với AI

"Viết bộ Unit Test bằng JUnit 5 kết hợp Mockito cho PasswordUtil, AuthFilter, LoginServlet, RegisterServlet, AdminGameController (gắn @Tag("smoke") cho các case trọng yếu). Đồng thời thiết kế framework Selenium WebDriver + TestNG theo mô hình Page Object Model (POM), tích hợp Extent Reports 5 tự động chụp ảnh màn hình sau mỗi test và file testng-smoke.xml chạy riêng nhóm smoke."

2.2. Kiến trúc mã nguồn kiểm thử đã triển khai

src/test/java/com/redzone/
├── util/
│   └── PasswordUtilTest.java          # JUnit 5 - kiểm thử băm mật khẩu SHA-256
├── filter/
│   └── AuthFilterTest.java            # JUnit 5 + Mockito - kiểm thử phân quyền & FilterChain
├── controller/
│   ├── LoginServletTest.java          # JUnit 5 + Mockito - kiểm thử đăng nhập, biên số dư, Cookie
│   ├── RegisterServletTest.java       # JUnit 5 + Mockito - kiểm thử đăng ký & ArgumentCaptor
│   └── AdminGameControllerTest.java   # JUnit 5 + Mockito - kiểm thử CRUD Controller Kho Game
└── ui/
    ├── base/
    │   └── BaseTest.java              # Khởi tạo ChromeDriver, WebDriverWait, ExtentReports, chụp ảnh
    ├── pages/
    │   ├── LoginPage.java             # POM trang đăng nhập (/index.jsp)
    │   ├── RegisterPage.java          # POM trang đăng ký (/register.jsp)
    │   └── GamePage.java              # POM trang CRUD Kho Game (/admin/games)
    └── tests/
        ├── AuthSeleniumTest.java      # 7 kịch bản UI Login / Logout / Register (smoke + regression)
        └── GameCrudTest.java          # 4 kịch bản UI Create -> Update -> Delete -> Validate Game


2.3. Các kỹ thuật chính áp dụng

Cô lập tầng Servlet/Filter bằng Mockito: Sử dụng @ExtendWith(MockitoExtension.class), @Mock cho HttpServletRequest, HttpServletResponse, HttpSession, FilterChain, TaiKhoanDAO, GameDAO; @InjectMocks để tiêm DAO giả lập vào Servlet; ArgumentCaptor để kiểm chứng chính xác thuộc tính của đối tượng TaiKhoan và Cookie (thời hạn 7 ngày, cờ HttpOnly).

Tách biệt Locator và Logic kiểm thử (POM): Toàn bộ selector (By.name, By.id, By.cssSelector, By.xpath) nằm trong LoginPage, RegisterPage, GamePage. Các lớp test chỉ gọi hành động nghiệp vụ (login, register, addGame, updateGame, deleteGame).

Báo cáo trực quan tự động: BaseTest.java dùng ExtentSparkReporter xuất báo cáo tại test-output/ExtentReport.html và tự động chụp ảnh màn hình đính kèm (test-output/screenshots/*.png) ở @AfterMethod cho cả trạng thái PASS và FAIL.

Phân nhóm chạy chọn lọc: Tách testng-smoke.xml (<include name="smoke"/>) để chạy nhanh 6 case cốt lõi và @Tag("smoke") trên JUnit 5 cho CI.

GIAI ĐOẠN 3: Xử lý lỗi & Debug cùng AI (6 sự cố thực tế)

Trong quá trình chạy thực tế trên IntelliJ, Tomcat 10, SQL Server và GitHub, hệ thống phát sinh 6 lỗi cụ thể. Sinh viên đã gửi log/stack trace để phối hợp cùng AI khoanh vùng nguyên nhân, kiểm chứng lại và khắc phục triệt để:

STT

Thành phần / Case lỗi

Triệu chứng & Log lỗi thực tế

Nguyên nhân gốc rễ

Cách xử lý & Kết quả xác minh

1

pom.xml & Maven test

Plugin surefire-junit-platform báo đỏ; khi dán cấu hình bị thiếu thẻ đóng </project>; chạy mvn test dễ đụng độ giữa JUnit 5 và TestNG.

Dự án dùng song song JUnit 5 và TestNG, nếu không chỉ định surefire-junit-platform và loại trừ package Selenium thì Maven sẽ chạy nhầm UI test trên môi trường không có Tomcat.

Bổ sung thẻ </project>, cấu hình <exclude>com/redzone/ui/**</exclude> và dependency surefire-junit-platform:3.2.5. Chạy mvn test đạt Tests run: 18, Failures: 0, BUILD SUCCESS.

2

UI_LOG_002_LoginMemberSuccess

TimeoutException: waiting for url to contain "/profile". Current url: "http://localhost:8080/login"

Hai nguyên nhân kết hợp: BASE_URL đang để dư /RedZoneSystem (web thực tế chạy tại http://localhost:8080) và tài khoản Member mẫu là member01 trong khi DB là member1.

Cập nhật BASE_URL = "http://localhost:8080" và MEMBER_USER = "member1" trong BaseTest.java. Chạy lại PASS.

3

UI_REG_001 & UI_CRUD_001

NoSuchElementException: Unable to locate element: *[name='fullName'] và #tab-monle input[name='tenMon']

1) Nhánh test không có giao diện Dịch vụ #tab-monle mà dùng game_list.jsp.



2) Trên register.jsp, hai ô username và password gắn readonly onfocus="this.removeAttribute('readonly');" để chặn autofill, khiến Selenium tương tác không ổn định.

1) Chuyển bài CRUD sang GamePage + GameCrudTest.



2) Trong RegisterPage.java, dùng WebDriverWait + click() + JavascriptExecutor gỡ thuộc tính readonly trước khi sendKeys(). Chạy lại PASS.

4

UI_CRUD_001_CreateGame (và 2 case Update/Delete bị Skip)

Selenium báo TimeoutException khi chờ game mới xuất hiện. Kiểm tra log Tomcat 10 thấy lỗi: SQLServerException: Invalid object name 'KHO_GAME' tại GameDAO.getAllGames(GameDAO.java:17) và GameDAO.addGame(GameDAO.java:43).

Cơ sở dữ liệu QUAN_LY_PHONG_GAME trên SQL Server local chưa được khởi tạo bảng dbo.KHO_GAME mà GameDAO truy vấn.

Chạy câu lệnh T-SQL tạo bảng dbo.KHO_GAME (gồm các cột MaGame, TenGame, NhaPhatHanh, TheLoai, Tag, HinhAnh) trong SQL Server. Chạy lại testng-smoke.xml đạt 6/6 PASS (exit code 0).

5

CTRL_LOG_006_WrongPassword (Bug thật trong mã nguồn web)

JUnit báo 1 test failed, 9 passed:



Wanted but not invoked: response.sendRedirect("/RedZoneSystem/index.jsp?error=invalid") tại LoginServletTest.java:126 (Actually, there were zero interactions with this mock).

Lỗi logic thật trong LoginServlet.doPost(): Chỉ có khối if (tk != null) { ... }, hoàn toàn thiếu nhánh else xử lý khi sai tài khoản/mật khẩu, khiến trình duyệt đứng im ở trang trắng /login.

Bổ sung nhánh else { response.sendRedirect(request.getContextPath() + "/index.jsp?error=invalid"); } vào LoginServlet.java, khởi động lại Tomcat. Re-test package controller đạt 10/10 PASS.

6

Git & GitHub Push

File gitignore thiếu dấu chấm đầu nên target/ không bị loại trừ; lần push đầu báo remote: fatal error in commit_refs_rules khi đẩy 59.96 MiB lên nhánh test.

Đặt tên file sai quy ước Git (.gitignore) và lỗi kiểm tra rulesets tạm thời từ máy chủ GitHub khi gói push lớn.

Đổi tên thành .gitignore, xác nhận thư mục target/ bị bỏ qua và thực hiện đẩy lại nhánh test thành công (* [new branch] test -> test, commit 4270b57).

GIAI ĐOẠN 4: Cấu hình CI/CD với GitHub Actions (Y5)

4.1. Prompt sử dụng với AI

"Viết file cấu hình GitHub Actions .github/workflows/ci-test.yml cho dự án Java 17 Maven tự động chạy test khi push hoặc pull_request, cho phép chọn chạy thủ công nhóm smoke hoặc all qua workflow_dispatch, và luôn upload báo cáo test lên Artifacts."

4.2. Nội dung file .github/workflows/ci-test.yml đã triển khai

name: RedZone Automation CI

on:
  push:
    branches: [ main, master, test ]
  pull_request:
    branches: [ main, master ]
  workflow_dispatch:
    inputs:
      test_group:
        description: 'Chon nhom test (smoke hoac all)'
        required: true
        default: 'smoke'

jobs:
  run-tests:
    runs-on: ubuntu-latest
    steps:
      - name: Checkout source code
        uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'
          cache: maven

      - name: Run Smoke Tests
        run: mvn test -Dgroups=smoke

      - name: Run All Unit Tests
        if: github.event_name != 'workflow_dispatch' || github.event.inputs.test_group == 'all'
        run: mvn test

      - name: Upload Test Reports to Artifacts
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: redzone-test-reports
          path: |
            target/surefire-reports/
            test-output/


4.3. Giải thích cơ chế hoạt động từng thành phần

Trigger (on): Tự động kích hoạt khi có push vào các nhánh main, master, test hoặc khi mở pull_request vào main/master; đồng thời hỗ trợ kích hoạt thủ công (workflow_dispatch) với tham số test_group (smoke hoặc all).

Môi trường chạy (ubuntu-latest + JDK 17): Sử dụng runner Ubuntu mới nhất, lấy mã nguồn bằng actions/checkout@v4 và cài đặt JDK 17 (Temurin) kèm bật cache: maven để rút ngắn thời gian tải thư viện giữa các lần chạy.

Thực thi kiểm thử theo tầng:

Bước Run Smoke Tests chạy lệnh mvn test -Dgroups=smoke nhằm xác minh nhanh các case cốt lõi (@Tag("smoke")).

Bước Run All Unit Tests chạy đầy đủ toàn bộ 18 case JUnit 5 + Mockito (trừ khi người dùng chọn thủ công chỉ chạy smoke).

Các UI test trong com/redzone/ui/** được cấu hình loại trừ khỏi Maven Surefire trên CI để tránh lỗi kết nối tới SQL Server và Tomcat chỉ chạy cục bộ.

Lưu trữ báo cáo (actions/upload-artifact@v4): Gắn điều kiện if: always() để kể cả khi có test case bị FAIL, hệ thống vẫn đóng gói và tải lên thư mục target/surefire-reports/ cùng test-output/ thành gói Artifact redzone-test-reports.

4.4. Minh chứng kết quả chạy thực tế trên GitHub Actions

Lần chạy: RedZone Automation CI #1 (Commit 4270b57 trên nhánh test, URL run: actions/runs/47543803487).

Trạng thái: Success (tổng thời gian 35 giây, job run-tests hoàn tất trong 31 giây).

Artifacts: Đã sinh thành công gói redzone-test-reports dung lượng 5.85 MB, có thể tải về kiểm tra trực tiếp.

GIAI ĐOẠN 5: Review, Tối ưu hóa & Bài học kinh nghiệm

5.1. Các điểm đã tối ưu sau quá trình Review cùng AI

Loại bỏ hoàn toàn chờ cứng (Thread.sleep): Toàn bộ GamePage, RegisterPage, AuthSeleniumTest và GameCrudTest đều dùng WebDriverWait kết hợp ExpectedConditions (chờ URL chuyển hướng, chờ modal mở, chờ alert xác nhận, chờ dòng dữ liệu xuất hiện/biến mất).

Xử lý ổn định tương tác giao diện: Sử dụng JavascriptExecutor để scrollIntoView({block:'center'}) trước khi bấm nút Sửa/Xóa trong bảng Kho Game và gỡ readonly ở trang Đăng ký, tránh lỗi ElementClickInterceptedException hay không nhập được chữ.

Tự làm sạch dữ liệu kiểm thử (Test Data Hygiene): Chuỗi test UI_CRUD_001 (Create) -> UI_CRUD_002 (Update) -> UI_CRUD_003 (Delete) sử dụng priority và dependsOnMethods thao tác trên cùng bản ghi "GTA V AutoTest", tự động xóa sạch dữ liệu sau khi kiểm thử xong để không gây rác bảng KHO_GAME.

Sẵn sàng cho môi trường Headless CI: BaseTest.java đã kiểm tra biến môi trường CI=true để tự động bật --headless=new, --no-sandbox, --disable-dev-shm-usage.

Tối ưu quản trị mã nguồn: Tạo .gitignore loại bỏ target/, .idea/, .smarttomcat/, *.iml, *.rar khỏi repository.

5.2. Nhận diện hạn chế & Hướng phát triển tiếp theo

Cảnh báo phiên bản GitHub Actions: Nhật ký Annotations trên GitHub ghi nhận 2 cảnh báo nâng cấp từ actions/setup-java@v4 (Node.js 20) lên v5 trong tương lai — không ảnh hưởng kết quả hiện tại nhưng có thể nâng cấp nhanh khi bảo trì.

Chạy Selenium E2E trực tiếp trên CI: Hiện tại GitHub Actions mới chạy bộ 18 Unit/Mockito test do ứng dụng phụ thuộc SQL Server và Tomcat local. Hướng mở rộng tiếp theo là sử dụng Docker Compose hoặc Testcontainers để dựng SQL Server + Tomcat ngay trên runner, từ đó chạy được toàn bộ 29/29 test case tự động trên cloud.

Danh mục minh chứng đính kèm khi nộp bài

Bảng kế hoạch & kết quả 29 Test Case: docs/RedZone_TestCases.xlsx (4 sheet, 29/29 PASS).

Báo cáo Selenium kèm ảnh chụp màn hình: test-output/ExtentReport.html và thư mục test-output/screenshots/.

Cấu hình chạy chọn lọc Smoke Test: testng-smoke.xml.

Cấu hình CI/CD & Ảnh chụp GitHub Actions: .github/workflows/ci-test.yml và gói Artifact redzone-test-reports (5.85 MB) trên nhánh test của repo Junna727-fgo/RedZoneSystem.

Tài liệu minh chứng AI 5 giai đoạn: docs/AI_Evidence.md.