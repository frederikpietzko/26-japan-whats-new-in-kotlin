package lateinitval

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

class Mailer {
    fun send(report: String) = println(report)
}

@Component
class ReportJobBefore {
    @Autowired
    lateinit var mailer: Mailer

    fun run() = mailer.send("report")
}

@Component
class ReportJob {
    @set:Autowired
    lateinit val mailer: Mailer

    fun run() = mailer.send("report")
}
