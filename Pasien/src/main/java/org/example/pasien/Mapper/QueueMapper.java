package org.example.pasien.Mapper;

import org.apache.ibatis.annotations.*;
import org.example.pasien.Entity.Queue;

@Mapper
public interface QueueMapper {

    @Insert("INSERT INTO queue (queueId, patientId, queueDate, status, queueType) VALUES (#{queueId}, #{patientId}, #{queueDate}, #{status}, #{queueType})")
    @Options(useGeneratedKeys = true, keyProperty = "queueId")
    void addQueue(Queue queue);

    @Select("SELECT * FROM queue WHERE queueId = #{queueId}")
    Queue getQueueByQueueId(Integer queueId);

    @Select("SELECT * FROM queue WHERE patientId = #{patientId} AND status = 'Waiting' ORDER BY queueDate LIMIT 1")
    Queue getQueueByPatientId(String patientId);

    @Update("UPDATE queue SET status=#{status} WHERE queueId=#{queueId}")
    void updateQueue(Queue queue);

    @Delete("DELETE FROM queue WHERE queueId = #{queueId}")
    void deleteQueue(Integer queueId);

}
