package serverrest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.*;

public class CarrinhoTest{

    private static String token;
    private static String usuarioId;

    @BeforeAll
    public static void setupTest(){
        RestAssured.baseURI = "https://serverest.dev";
    }

    @Test
    public void teste01_getById(){
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .log().all()
                .get("usuarios/0uxuPY0cbmQhpEz1")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .log().all();
    }

    @Test
    public void teste02_getById() {
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .log().all()
                .get("usuarios/NboKFXdWBP3irjtb")
                .then()
                .statusCode(HttpStatus.SC_OK)
                .log().all();
    }

    @Test
    public void teste03_login() {
        RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body("\n" + "{" + "\n" +
                                    "\"email\": \"cNathan22@hotmail.com\",\n" +
                                    "  \"password\": \"123456\" " + "\n" +
                                    "}"
                    )
                    .log().all()
                .when()
                    .post("/login")
                .then()
                    .statusCode(HttpStatus.SC_OK)
                    .log().all();
    }

    @Test
    public void teste04_postUserBR() {
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(
                        "{" +
                                "\"nome\": \"Lucas Henrique\",\n" +
                                "  \"email\": \"lucashss@qa.com.br\",\n" +
                                "  \"password\": \"123321\",\n" +
                                "  \"administrador\": \"true\"" +
                                "}"
                )
                .log().all()
                .when()
                .post("/usuarios")
                .then()
                .statusCode(HttpStatus.SC_BAD_REQUEST)
                .log().all();
    }

    @Test
    public void teste05_postUser() {
        usuarioId = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(
                        "{" +
                                "\"nome\": \"Lucas Henrique\",\n" +
                                "  \"email\": \"qa@qa.com.br\",\n" +
                                "  \"password\": \"123321\",\n" +
                                "  \"administrador\": \"true\"" +
                                "}"
                )
                .log().all()
                .when()
                .post("/usuarios")
                .then()
                .statusCode(HttpStatus.SC_CREATED)
                .extract()
                .path("_id");
    }


    @Test
    public void teste06_getById() {
        RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .log().all()
                    .get("/usuarios/" + usuarioId)
                .then()
                    .statusCode(HttpStatus.SC_OK)
                    .body("nome", is("Lucas Henrique"))
                    .log().all();
    }


    @Test
    public void teste07_login() {
        token = RestAssured
                .given()
                    .contentType(ContentType.JSON)
                    .body("\n" + "{" + "\n" +
                            "\"email\": \"lucashss@qa.com.br\",\n" +
                            "  \"password\": \"123321\" " + "\n" +
                            "}"
                    )
                    .log().all()
                .when()
                    .post("/login")
                .then()
                    .statusCode(HttpStatus.SC_OK)
                    .extract()
                    .path("authorization");
        System.out.println("Token capturado: " + token);
    }

    @Test
    public void teste08_postProduct() {
        RestAssured
                .given()
                .contentType(ContentType.JSON)
                .header("Authorization", token)
                .body("{\n" +
                        "  \"nome\": \"Caneta BIC Azul Especial\",\n" +
                        "  \"preco\": 5,\n" +
                        "  \"descricao\": \"Caneta com tampa antiasfixia\",\n" +
                        "  \"quantidade\": 100\n" +
                        "}"
                )
                .log().all()
                .when()
                    .post("/produtos")
                .then()
                    .statusCode(HttpStatus.SC_CREATED)
                    .log().all();
    }

    @AfterAll
    public static void aposTodosOsTestes(){
        System.out.println("Entrei no AfterAll");
    }

}
