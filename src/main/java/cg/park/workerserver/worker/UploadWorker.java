package cg.park.workerserver.worker;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class UploadWorker {

    private final RabbitTemplate rabbitTemplate;

    public UploadWorker(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "imageQueue")
    public void process(String filename) {
        try {
            System.out.println("2. 업로드 처리 중: "+filename);
            // 예: 이미지 처리 로직
            if(filename.contains("fail")) {
                throw new RuntimeException("파일 이름 예외처리");
            }
            Thread.sleep(3000);
            System.out.println("3. 업로드 처리 완료: "+filename);
            rabbitTemplate.convertAndSend("workerQueue", filename);
        } catch (Exception e) {
            System.out.println("ERROR 처리 실패되었습니다.: "+filename+"\n"+e);
        }
    }
}
