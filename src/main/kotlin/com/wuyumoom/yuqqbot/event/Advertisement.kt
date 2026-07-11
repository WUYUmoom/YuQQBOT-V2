package com.wuyumoom.yuqqbot.event

import com.wuyumoom.yuqqbot.YuQQBot
import com.wuyumoom.yuqqbot.config.ConfigManager
import java.io.IOException
import java.io.PrintWriter
import java.net.Socket

class Advertisement(val accept : Socket): Thread()  {
    companion object {
        var string: String = ConfigManager.config.getStringList("Advertisement.Message").joinToString("￥")
    }
    override fun run() {
        try {
            val out = PrintWriter(accept.getOutputStream(), true)
            out.println(string)
            out.close()
            accept.close()
        } catch (e: IOException) {
            YuQQBot.sendMessage("&b广告发送失败!: " + e.message)
        }
        YuQQBot.sendMessage("发送广告")
    }
}