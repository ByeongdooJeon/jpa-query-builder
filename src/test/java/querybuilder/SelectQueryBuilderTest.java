package querybuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SelectQueryBuilderTest {

  @Test
  void 기본_SELECT_쿼리_생성() {
    String sql = new SelectQueryBuilder()
        .select("id", "name")
        .from("users")
        .build();

    assertEquals("SELECT id, name FROM users", sql);
  }

  @Test
  void SELECT_없이_호출하면_기본값_사용() {
    String sql = new SelectQueryBuilder()
        .from("users")
        .build();

    assertEquals("SELECT * FROM users", sql);
  }

  @Test
  void FROM_없이_빌드하면_예외_발생() {
    SelectQueryBuilder builder = new SelectQueryBuilder()
        .select("*");

    assertThrows(IllegalStateException.class, builder::build);
  }

  @Test
  void LIMIT_0_이하_예외_발생() {
    SelectQueryBuilder builder = new SelectQueryBuilder()
        .from("test")
        .limit(0);

    assertThrows(IllegalArgumentException.class, builder::build);
  }

  @Test
  void 사용_예시_1() {
    // 예시 1: 기본 조회
    String sql = new SelectQueryBuilder()
        .select("id", "name", "age")
        .from("users")
        .build();

    assertEquals("SELECT id, name, age FROM users", sql);
  }

  @Test
  void 사용_예시_2() {
    // 예시 2: 정렬 추가
    String sql = new SelectQueryBuilder()
        .select("*")
        .from("users")
        .orderBy("age", "DESC")
        .build();

    assertEquals("SELECT * FROM users ORDER BY age DESC", sql);
  }

  @Test
  void 사용_예시_3() {
    // 예시 3: LIMIT 추가
    String sql = new SelectQueryBuilder()
        .select("id", "name")
        .from("users")
        .orderBy("id", "ASC")
        .limit(10)
        .build();

    assertEquals("SELECT id, name FROM users ORDER BY id ASC LIMIT 10", sql);
  }
}