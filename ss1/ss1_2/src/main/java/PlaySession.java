import org.springframework.stereotype.Component;

@Component
public class PlaySession {
    private double playTime = 0;

    public void addTime(double time) {
        this.playTime += time;
    }
}

/*
* Nguyên nhân lỗi: Khi dùng @Component sẽ chỉ có 1 instance duy nhất nên mỗi lần gọi addTime thì playTime sẽ bị cộng dồn
* */