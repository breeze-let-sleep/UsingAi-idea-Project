package com.hyltest.deepseek.mapper;

import com.hyltest.deepseek.pojo.ChatDeepseek;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ChatMapper {


    /**
     * 保存用户会话ID
     */
    @Insert("insert into chat_deepseek(user_id,conversation_id) values(#{userId},#{conversationId})")
    void saveConversationId(ChatDeepseek chatDeepseek);

    /**
     * 根据用户ID查询会话ID
     */
    @Select("select conversation_id from chat_deepseek where user_id=#{userId}")
    List<String> getHistoryListByUserId(String userId);
}
