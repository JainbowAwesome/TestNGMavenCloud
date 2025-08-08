package examples;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.testit.annotations.*;

public class AnnotationTests2 {

    @DataProvider(name = "TestDP")
    private static Object[][] testDP() {
        return new Object[][]{
                {1, 1},
                {1, 2}
        };
    }

    @ExternalId("{a},{b}")
    @DisplayName("Test with {a},{b}")
    @Test(dataProvider = "TestDP")
    public void test(int a, int b) {
        Assert.assertEquals(a, b);
    }
}
