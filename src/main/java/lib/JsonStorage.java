package lib;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class JsonStorage {

    // Khởi tạo Gson với cấu hình in ra JSON có thụt lề, dễ đọc
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    /**
     * Đọc một danh sách đối tượng từ tệp JSON.
     * Nếu tệp không tồn tại, trả về một danh sách rỗng thay vì báo lỗi.
     */
    public static <T> List<T> readList(String filePath, Type listType) {
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(path.toFile())) {
            List<T> data = gson.fromJson(reader, listType);
            return data != null ? data : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Lỗi khi đọc dữ liệu từ tệp: " + filePath);
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    /**
     * Ghi một danh sách đối tượng xuống tệp JSON.
     * Tự động tạo thư mục cha nếu nó chưa tồn tại.
     */
    public static <T> void writeList(String filePath, List<T> list) {
        Path path = Paths.get(filePath);

        try {
            // Đảm bảo thư mục chứa tệp đã được tạo
            Files.createDirectories(path.getParent());

            try (FileWriter writer = new FileWriter(path.toFile())) {
                gson.toJson(list, writer);
            }
        } catch (IOException e) {
            System.err.println("Lỗi khi ghi dữ liệu xuống tệp: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * Hàm hỗ trợ tạo TypeToken cho danh sách các đối tượng Generic.
     * Ví dụ: JsonStorage.getListType(Offer.class)
     */
    public static Type getListType(Class<?> clazz) {
        return TypeToken.getParameterized(List.class, clazz).getType();
    }
}