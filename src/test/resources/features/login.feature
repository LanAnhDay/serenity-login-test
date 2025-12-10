Feature: User Login
  Background:
    Given User navigates to Login page from Home page

  @ValidCredentials
  Scenario Outline: Login with valid credentials
    When User logs in with username "<username>" and password "<password>"
    Then Course page should be displayed
    Examples:
      | username                     | password |
      | Test2                        | Test22!! |
      | nguyenlananh012004@gmail.com | Test22!! |

  @InvalidCredentials
  Scenario Outline: Login with invalid credentials
    When User logs in with username "<username>" and password "<password>"
    Then Error message "<errorMessage>" should be displayed

    Examples:
    | username | password    | errorMessage     |
    | Test1    |             | Vui lòng nhập đầy đủ thông tin.            |
    |          | Test1       | Vui lòng nhập đầy đủ thông tin.            |
    |          |             | Vui lòng nhập đầy đủ thông tin.            |
    | Test1    | Test1       | Thông tin đăng nhập không chính xác.       |
    | $$$$$    | ££££££££    | Tên đăng nhập hoặc email không tồn tại.    |
    | Test     | Test11!!    | Tên đăng nhập hoặc email không tồn tại.    |
