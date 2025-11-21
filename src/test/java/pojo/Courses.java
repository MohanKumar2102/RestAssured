package pojo;

import java.util.List;

public class Courses {
    List<WebAutomation> webAutomation;
    List<Api> api;
    List<Mobile> mobile;

    public List<Api> getApi() {
        return api;
    }

    public List<WebAutomation> getWebAutomation() {
        return webAutomation;
    }

    public List<Mobile> getMobile() {
        return mobile;
    }



    public void setWebAutomation(List<WebAutomation> webAutomation) {
        this.webAutomation = webAutomation;
    }

    public void setMobile(List<Mobile> mobile) {
        this.mobile = mobile;
    }

    public void setApi(List<Api> api) {
        this.api = api;
    }
}
