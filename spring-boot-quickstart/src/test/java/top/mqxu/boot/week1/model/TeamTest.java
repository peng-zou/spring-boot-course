package top.mqxu.boot.week1.model;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Slf4j
class TeamTest {
    @Resource
    private Team team;

    @Test
    void testTeam() {
        log.info("team: {}", team);
        // 测试leader是否为mqxu
        assertEquals("mqxu", team.getLeader());

        // 判断手机号格式是否正确
        assertTrue(team.getPhone().matches("^[0-9]{11}$"));

        // 测试团队年龄是否在1-5之间
        assertTrue(team.getAge() >= 1 && team.getAge() <= 5);

        // 判断创建时间是否在当前时间之前
        assertTrue(team.getCreateDate().isBefore(LocalDate.now()));
    }

}