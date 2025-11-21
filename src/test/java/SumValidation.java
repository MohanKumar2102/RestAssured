import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidation {
    @Test
    public void sumOfCourses(){
        JsonPath js = new JsonPath(payload.CoursePrice());
        int coursesCount = js.getInt("courses.size()");
        int total = js.getInt("dashboard.purchaseAmount");

        int actualTotal = 0;
        for(int i=0;i<coursesCount;i++){

            actualTotal+=js.getInt("courses["+i+"].price")*js.getInt("courses["+i+"].copies");

        }
        System.out.println(actualTotal);
        Assert.assertEquals(actualTotal,total);
    }
}
