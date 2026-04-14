package querybuilder;

// SELECT id, name FROM users ORDER BY age DESC LIMIT 10
public class SelectQueryBuilder {

  private static final String REPLACE_CHAR = "{}";
  private static final String SELECT_CLAUSE = "SELECT " + REPLACE_CHAR;
  private static final String FROM_CLAUSE = " FROM " + REPLACE_CHAR;
  private static final String ORDER_BY_CLAUSE = " ORDER BY " + REPLACE_CHAR;
  private static final String ORDER_BY_DIRECTION_CLAUSE = " " + REPLACE_CHAR;
  private static final String LIMIT_CLAUSE = " LIMIT " + REPLACE_CHAR;
  private static final String DIRECTION_ASC = "ASC";
  private static final String DIRECTION_DESC = "DESC";

  private String[] columns;
  private String table;
  private String sortColumn;
  private String sortDirection;
  private Integer limit;

  private String query;

  /**
   * SELECT 절 지정
   *
   * @param columns 컬럼명 (가변 인자)
   * @return this (메서드 체이닝)
   */
  public SelectQueryBuilder select(String... columns) {
    this.columns = columns;
    return this;
  }

  /**
   * FROM 절 지정
   *
   * @param table 테이블명
   * @return this
   */
  public SelectQueryBuilder from(String table) {
    this.table = table;
    return this;
  }

  /**
   * ORDER BY 절 지정
   *
   * @param column    정렬 컬럼
   * @param direction "ASC" 또는 "DESC"
   * @return this
   */
  public SelectQueryBuilder orderBy(String column, String direction) {
    // TODO 예외처리, 자유 순서
    this.sortColumn = column;
    this.sortDirection = direction;
    return this;
  }

  /**
   * LIMIT 절 지정
   *
   * @param limit 조회 개수
   * @return this
   */
  public SelectQueryBuilder limit(int limit) {
    this.limit = limit;
    return this;
  }

  /**
   * SQL 문자열 생성
   *
   * @return 생성된 SQL
   */
  public String build() {
    if (table == null) {
      throw new IllegalStateException();
    }
    if (limit != null && limit <= 0) {
      throw new IllegalArgumentException();
    }
    if (sortDirection != null && !(DIRECTION_ASC.equals(sortDirection) || DIRECTION_DESC.equals(sortDirection))) {
      throw new IllegalArgumentException();
    }

    if (columns == null) {
      columns = new String[]{"*"};
    }

    StringBuilder sb = new StringBuilder();
    sb.append(replace(SELECT_CLAUSE, String.join(", ", columns)));
    sb.append(replace(FROM_CLAUSE, table));
    if (sortColumn != null) {
      sb.append(replace(ORDER_BY_CLAUSE, sortColumn));
      sb.append(replace(ORDER_BY_DIRECTION_CLAUSE, sortDirection == null ? DIRECTION_ASC : sortDirection));
    }

    if (limit != null) {
      sb.append(replace(LIMIT_CLAUSE, limit.toString()));
    }

    return sb.toString();
  }

  private String replace(String clauseTemplate, String replacement) {
    return clauseTemplate.replace(REPLACE_CHAR, replacement);
  }
}