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

    /**
     * 根据用户ID和会话id查询是否存在会话id
     * @param userId 用户id
     * @param conversationId 会话id
     * @return 行数据组成的集合
     */
    @Select("select user_id,conversation_id from chat_deepseek where user_id=#{userId} and conversation_id=#{conversationId}")
    List<ChatDeepseek> isContainConversationId(String userId, String conversationId);
}
