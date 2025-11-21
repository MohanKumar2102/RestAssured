import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
    public static void main(String []args){
        JsonPath js = new JsonPath(payload.CoursePrice());

        int coursesCount = js.getInt("courses.size()");
        System.out.println(coursesCount);
        int totalAmt = js.getInt("dashboard.purchaseAmount");
        System.out.println(totalAmt);

        String course1 = js.getString("courses[0].title");
        System.out.println(course1);

        for(int i=0;i<coursesCount;i++){
            System.out.println(js.getString("courses["+i+"].title"));
            System.out.println(js.getInt("courses["+i+"].price"));
        }

        for(int i=0;i<coursesCount;i++){
            String courseTitle = js.getString("courses["+i+"].title");
            if(courseTitle.equalsIgnoreCase("RPA"))
                System.out.println(js.getInt("courses["+i+"].copies"));
            break;
        }


    }
}
