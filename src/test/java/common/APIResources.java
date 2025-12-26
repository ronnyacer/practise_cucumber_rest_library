package common;

public enum APIResources {


    addBookAPi("/Library/Addbook.php"),
    deleteBookAPI("/Library/DeleteBook.php"),
    GetBookAPI("/Library/GetBook.php");
    private String resources;

    APIResources(String resources) {
        this.resources = resources;
    }

    public String getResources() {
        return resources;
    }


}
