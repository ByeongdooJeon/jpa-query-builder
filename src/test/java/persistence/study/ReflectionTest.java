package persistence.study;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReflectionTest {

  private static final Logger logger = LoggerFactory.getLogger(ReflectionTest.class);

  @Test
  @DisplayName("Car 객체 정보 가져오기")
  void showClass() {
    Class<Car> carClass = Car.class;
    logger.debug(carClass.getName());

    // 여기에 코드 작성
    // 요구 사항 1 - 클래스 정보 출력
//    Field: name (class java.lang.String)
//    Field: price (int)
//
//    Constructor: Car()
//    Constructor: Car(java.lang.String, int)
//
//    Method: getName() -> class java.lang.String
//    Method: getPrice() -> int
//    Method: printView() -> void
//    Method: testGetName() -> class java.lang.String
//    Method: testGetPrice() -> class java.lang.String
    for (Field declaredField : carClass.getDeclaredFields()) {
      logger.debug("Field: {} ({})", declaredField.getName(), declaredField.getType());
    }
    printEmptyLine();
    for (Constructor<?> constructor : carClass.getConstructors()) {
      var paramTypes = Arrays.stream(constructor.getParameterTypes()).map(Class::getTypeName).toList();
      var paramTypesStr = String.join(", ", paramTypes);
      logger.debug("Constructor: {}({})", constructor.getName(), paramTypesStr);
    }
    printEmptyLine();
    for (Method method : carClass.getDeclaredMethods()) {
      logger.debug("Method: {}() -> {}", method.getName(), method.getReturnType());
    }
  }

  @Test
  @DisplayName("test로 시작하는 메서드 실행")
  void testMethodRun() throws Exception {
    Class<Car> carClass = Car.class;

    // 여기에 코드 작성
    // 요구 사항 2 - test로 시작하는 메소드 실행
//    Method: testGetName() -> Result: test : null
//    Method: testGetPrice() -> Result: test : 0
    var carInstance = carClass.getDeclaredConstructor().newInstance();
    for (Method method : carClass.getDeclaredMethods()) {
      if (method.getName().startsWith("test")) {
        var result = method.invoke(carInstance);
        logger.debug("Method: {}() -> Result: {}", method.getName(), result);
      }
    }
  }

  @Test
  @DisplayName("@PrintView 애노테이션 메서드 실행")
  void testAnnotationMethodRun() throws Exception {
    Class<Car> carClass = Car.class;

    // 여기에 코드 작성
    for (Method method : carClass.getDeclaredMethods()) {
      var hasPrintViewAnnotation = Arrays.stream(method.getDeclaredAnnotations())
          .anyMatch(it -> it.annotationType().equals(PrintView.class));
      if (hasPrintViewAnnotation) {
        method.invoke(carClass.getDeclaredConstructor().newInstance());
      }
    }
  }

  @Test
  @DisplayName("private 필드에 값 할당")
  void privateFieldAccess() throws Exception {
    Class<Car> carClass = Car.class;

    // 여기에 코드 작성
    // Java Reflection API를 활용하여 Car 클래스의 private 필드(name, price)에 값을 할당한다.
    var carInstance = carClass.getDeclaredConstructor().newInstance();
    for (Field field : carClass.getDeclaredFields()) {
      if (field.getName().equals("name")) {
        field.setAccessible(true);
        field.set(carInstance, "car");
      }
      if (field.getName().equals("price")) {
        field.setAccessible(true);
        field.setInt(carInstance, 100);
      }
    }

    logger.debug(carInstance.testGetName());
    logger.debug(carInstance.testGetPrice());
  }

  @Test
  @DisplayName("인자를 가진 생성자의 인스턴스 생성")
  void constructorWithArgs() throws Exception {
    Class<Car> carClass = Car.class;

    // 여기에 코드 작성
    // Car 클래스의 Car(String name, int price) 생성자를 Reflection으로 찾아서 인스턴스를 생성한다.
    for (Constructor<?> constructor : carClass.getConstructors()) {
      var paramTypes = constructor.getParameterTypes();
      if (paramTypes.length == 2
          && paramTypes[0].getTypeName().equals(String.class.getTypeName())
          && paramTypes[1].getTypeName().equals("int")) {
        Car carInstance = (Car) constructor.newInstance("car", 100);
        logger.debug(carInstance.testGetName());
        logger.debug(carInstance.testGetPrice());
      }
    }
  }

  private void printEmptyLine() {
    logger.debug("");
  }
}
