package lib;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * Repository<T> quản lý một danh sách đối tượng (Offer, Sponsorship hoặc Bill)
 * và đồng bộ ngay với một file JSON trên đĩa.
 *
 * Nguyên tắc: MỌI thay đổi (add, update, remove) đều gọi save() ngay sau đó
 * để tránh mất dữ liệu khi ứng dụng tắt đột ngột (theo mục 3 của đặc tả).
 */
public class Repository<T> {

    private final String filePath;
    private final Type listType;
    private final Function<T, String> idExtractor;
    private List<T> items;

    /**
     * @param filePath    đường dẫn file JSON, ví dụ "data/offers.json"
     * @param listType    kiểu danh sách, ví dụ JsonStorage.listTypeOf(Offer.class)
     * @param idExtractor hàm lấy id từ một đối tượng T, ví dụ Offer::getId
     */
    public Repository(String filePath, Type listType, Function<T, String> idExtractor) {
        this.filePath = filePath;
        this.listType = listType;
        this.idExtractor = idExtractor;
        this.items = JsonStorage.readList(filePath, listType);// đọc file json
    }

    /** Trả về danh sách hiện có trong bộ nhớ (đã đồng bộ với file). */
    public List<T> getAll() {
        return items;
    }

    /** Tìm một đối tượng theo id. */
    public Optional<T> findById(String id) {
        return items.stream()
                .filter(item -> idExtractor.apply(item).equals(id))
                .findFirst();
    }

    /** Thêm một đối tượng mới và lưu ngay xuống file. */
    public void add(T item) {
        items.add(item);
        save();
    }

    /** Xóa một đối tượng theo id và lưu ngay xuống file. */
    public void removeById(String id) {
        items.removeIf(item -> idExtractor.apply(item).equals(id));
        save();
    }

    /** Ghi đè toàn bộ danh sách hiện tại xuống file JSON. */
    public void save() {
        JsonStorage.writeList(filePath, items);
    }

    /** Đọc lại dữ liệu từ file, bỏ qua các thay đổi chưa lưu trong bộ nhớ. */
    public void reload() {
        items = JsonStorage.readList(filePath, listType);
    }

    /** Lấy danh sách các đối tượng đang ở trạng thái cho trước (vd "PENDING"). */
    public List<T> findByStatus(String status, Function<T, String> statusExtractor) {
        List<T> result = new ArrayList<>();
        for (T item : items) {
            if (statusExtractor.apply(item).equals(status)) {
                result.add(item);
            }
        }
        return result;
    }
}