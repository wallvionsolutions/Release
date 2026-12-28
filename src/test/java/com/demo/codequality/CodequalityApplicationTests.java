
package com.demo.codequality;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.mockito.Mockito.mockStatic;

@SpringBootTest
class CodequalityApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void mainMethodRunsSpringApplication() {
        String[] args = {};

        try (MockedStatic<SpringApplication> mocked =
                     mockStatic(SpringApplication.class)) {

            CodequalityApplication.main(args);

            mocked.verify(() ->
                    SpringApplication.run(CodequalityApplication.class, args));
        }
    }
}
