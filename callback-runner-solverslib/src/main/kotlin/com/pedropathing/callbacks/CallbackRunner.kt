package com.pedropathing.callbacks

import com.pedropathing.follower.Follower
import com.pedropathing.paths.curves.Curve
import com.qualcomm.robotcore.util.RobotLog
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.Subsystem

class CallbackRunner(private val follower: Follower) : Command {

    companion object : Subsystem {
        const val TAG = "PedroPathingDSL CallbackRunner"
    }

    private var lastCurve: Curve? = null
    private val requirements = setOf(Companion)

    override fun getRequirements() = requirements
    override fun initialize() {
        if (callbacksMap.isEmpty()) RobotLog.ww(TAG, "CallbackRunner started with no callbacks")
    }
    override fun execute() {
        val curve = follower.currentCurve()
        if (lastCurve != null && lastCurve != curve) callbacksMap -= lastCurve
        lastCurve = curve
        val currentCallbackList = callbacksMap[curve] ?: return
        val iter = currentCallbackList.iterator()
        while(iter.hasNext()) {
            val current = iter.next()
            if (current.shouldRun(follower)) {
                current.callback()
                iter.remove()
            }
        }
        if (currentCallbackList.isEmpty()) callbacksMap -= curve
    }

    override fun toString() = TAG
    override fun getName() = TAG
}