package com.entrika101.domain.engine

import com.entrika101.data.model.Question
import com.entrika101.domain.model.TrollEventType

object EventScheduler {
    fun schedule(question: Question): List<TrollEventType> = question.events.toList()
}
