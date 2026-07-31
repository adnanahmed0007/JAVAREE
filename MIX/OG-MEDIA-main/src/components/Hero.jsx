import { useEffect, useRef, useState } from 'react'
import { motion as Motion } from 'framer-motion'
import { heroStats, quickFocusOptions } from '../data/content'
import heroShowcaseVideo from '../../ved_2.mp4'

const heroContentVariants = {
  hidden: {},
  visible: {
    transition: {
      staggerChildren: 0.14,
    },
  },
}

const heroItemVariants = {
  hidden: { opacity: 0, y: 28 },
  visible: {
    opacity: 1,
    y: 0,
    transition: {
      duration: 0.72,
      ease: [0.22, 1, 0.36, 1],
    },
  },
}

function MetricBar({ label, value, delay }) {
  const [isVisible, setIsVisible] = useState(false)
  const barRef = useRef(null)

  useEffect(() => {
    const node = barRef.current

    if (!node) {
      return undefined
    }

    const observer = new IntersectionObserver(
      ([entry]) => {
        if (entry.isIntersecting) {
          setIsVisible(true)
          observer.unobserve(entry.target)
        }
      },
      { threshold: 0.45 },
    )

    observer.observe(node)

    return () => observer.disconnect()
  }, [])

  return (
    <div ref={barRef}>
      <div className="flex items-center justify-between text-sm uppercase tracking-[0.16em] text-zinc-500">
        <span>{label}</span>
        <span>{value}</span>
      </div>
      <div className="mt-3 h-2 rounded-full bg-white/8">
        <div
          className="h-2 rounded-full bg-[#39FF14] transition-transform duration-[1100ms] ease-[cubic-bezier(0.22,1,0.36,1)]"
          style={{
            width: value,
            transform: isVisible ? 'scaleX(1)' : 'scaleX(0)',
            transformOrigin: 'left',
            transitionDelay: `${delay}ms`,
          }}
        />
      </div>
    </div>
  )
}

function Hero() {
  return (
    <section
      id="home"
      className="relative isolate overflow-hidden border-b border-white/6 bg-[radial-gradient(circle_at_top,_rgba(117,82,255,0.18),_transparent_32%),radial-gradient(circle_at_80%_18%,_rgba(57,255,20,0.12),_transparent_20%),linear-gradient(180deg,_#07070c_0%,_#020202_48%,_#000000_100%)]"
    >
      <div className="absolute inset-0 z-0">
        <div className="absolute inset-0 bg-[linear-gradient(90deg,_rgba(0,0,0,0.86)_0%,_rgba(5,5,10,0.68)_44%,_rgba(0,0,0,0.86)_100%)]" />
        <div className="absolute inset-0 bg-[radial-gradient(circle_at_15%_18%,_rgba(117,82,255,0.2),_transparent_24%),radial-gradient(circle_at_74%_20%,_rgba(95,58,255,0.2),_transparent_22%),radial-gradient(circle_at_50%_100%,_rgba(57,255,20,0.08),_transparent_28%)]" />
      </div>
      <div className="absolute left-0 top-0 z-[1] h-full w-full bg-transparent" />
      <div className="absolute right-[-4rem] top-10 z-[1] h-56 w-56 rounded-full bg-[#7552ff]/16 blur-[120px]" />
      <div className="absolute left-[-4rem] top-34 z-[1] h-44 w-44 rounded-full bg-white/4 blur-[110px]" />

      <div className="relative z-10 mx-auto max-w-7xl px-3 pb-20 pt-20 sm:px-6 lg:px-8 lg:pb-28 lg:pt-24">
        <div className="grid items-start gap-x-5 gap-y-8 sm:grid-cols-[minmax(0,1fr)_230px] lg:grid-cols-[1.05fr_0.95fr]">
          <Motion.div variants={heroContentVariants} initial="hidden" animate="visible">
          <Motion.div
            variants={heroItemVariants}
            className="inline-flex items-center gap-2 rounded-full border border-[#7b5cff]/25 bg-[#7b5cff]/10 px-3 py-1.5 text-[0.62rem] uppercase tracking-[0.24em] text-[#39FF14] sm:gap-3 sm:px-4 sm:py-2 sm:text-sm"
          >
            <span className="size-2 rounded-full bg-[#39FF14]" />
            Digital dominance systems
          </Motion.div>
          <Motion.h1
            variants={heroItemVariants}
            className="mt-5 max-w-xl font-display text-[2.7rem] font-semibold uppercase leading-[0.9] tracking-[0.03em] text-white sm:mt-8 sm:text-6xl lg:text-[5.3rem]"
          >
            Digital dominance
            <span className="mt-2 block text-[#39FF14]">
              starts here.
            </span>
          </Motion.h1>
          <Motion.p
            variants={heroItemVariants}
            className="mt-4 max-w-md text-sm leading-7 text-zinc-400 sm:mt-6 sm:text-lg sm:leading-8"
          >
            We blend creativity, AI, and performance to scale brands beyond
            limits. No fluff. No cheap agency energy. Just systems that push
            serious brands forward.
          </Motion.p>
          <Motion.div
            variants={heroItemVariants}
            className="mt-7 flex flex-col gap-3 sm:mt-10 sm:flex-row sm:gap-4"
          >
            <a
              href="#services"
              className="inline-flex items-center justify-center rounded-full bg-[#f7f4ff] px-5 py-3 text-[0.72rem] font-semibold uppercase tracking-[0.18em] text-[#1b1039] transition-[transform,background-color,box-shadow] duration-300 hover:scale-[1.03] hover:bg-white sm:px-7 sm:py-3.5 sm:text-base sm:tracking-[0.14em]"
            >
              Explore Services
            </a>
            <a
              href="#footer"
              className="inline-flex items-center justify-center rounded-full border border-white/12 bg-white/[0.03] px-5 py-3 text-[0.72rem] font-semibold uppercase tracking-[0.18em] text-white transition duration-300 hover:border-[#7b5cff]/50 hover:text-[#b9a6ff] sm:px-7 sm:py-3.5 sm:text-base sm:tracking-[0.14em]"
            >
              Book Strategy Call
            </a>
          </Motion.div>
          </Motion.div>

          <Motion.div
            variants={heroItemVariants}
            initial="hidden"
            animate="visible"
            className="relative mx-auto w-full max-w-[17rem] self-end sm:max-w-sm lg:mt-14 lg:max-w-xl"
          >
            <div className="absolute inset-x-8 bottom-3 h-16 rounded-full bg-[#7b5cff]/35 blur-3xl" />
            <div className="absolute inset-y-10 right-2 w-12 rounded-full bg-[#39FF14]/18 blur-3xl" />
            {/* Removed the outer border-white/10 class here */}
            <div >
              {/* Removed the inner shadow border here */}
              <div className="overflow-hidden rounded-[1.35rem] bg-[#050507] sm:rounded-[1.6rem]">
                <video
                  className="aspect-[9/16] w-full object-cover object-center"
                  autoPlay
                  muted
                  loop
                  playsInline
                  preload="auto"
                >
                  <source src={heroShowcaseVideo} type="video/mp4" />
                </video>
              </div>
            </div>
          </Motion.div>

          <Motion.dl
            variants={heroItemVariants}
            initial="hidden"
            animate="visible"
            className="grid gap-3 sm:col-span-2 sm:grid-cols-3 sm:gap-0 sm:overflow-hidden sm:rounded-[1.7rem] sm:border sm:border-white/10 sm:bg-[#0a0a12]/88 sm:shadow-[0_24px_80px_rgba(0,0,0,0.38)]"
          >
            {heroStats.map((stat, index) => (
              <div
                key={stat.label}
                className={`rounded-[1.35rem] border border-white/10 bg-white/[0.03] p-4 sm:rounded-none sm:border-y-0 sm:bg-transparent sm:p-6 ${
                  index !== heroStats.length - 1 ? 'sm:border-r sm:border-white/10' : ''
                }`}
              >
                <dt className="text-[0.58rem] uppercase tracking-[0.22em] text-zinc-500 sm:text-xs sm:tracking-[0.26em]">
                  {stat.label}
                </dt>
                <dd className="mt-2 font-display text-2xl font-semibold uppercase tracking-[0.03em] text-white sm:mt-3 sm:text-3xl">
                  {stat.value}
                </dd>
              </div>
            ))}
          </Motion.dl>

          <div className="sm:col-span-2">
            <div className="relative mx-auto mt-2 w-full max-w-5xl sm:mt-6 lg:mt-10">
              <div className="absolute -left-10 top-12 hidden h-24 w-24 rounded-full bg-[#39FF14]/15 blur-3xl sm:block" />
              <div className="absolute -right-6 bottom-4 hidden h-32 w-32 rounded-full bg-white/8 blur-3xl sm:block" />
              <div className="relative overflow-hidden rounded-[2rem] border border-white/10 bg-[linear-gradient(180deg,_rgba(255,255,255,0.04),_rgba(255,255,255,0.02))] p-5 shadow-[0_35px_120px_rgba(0,0,0,0.55)] backdrop-blur-xl">
                <div className="rounded-[1.6rem] border border-white/10 bg-[#050505] p-6">
                  <div className="flex items-center justify-between">
                    <div>
                      <p className="text-sm uppercase tracking-[0.24em] text-[#39FF14]">
                        OG Control Room
                      </p>
                      <p className="mt-2 font-display text-2xl font-semibold uppercase tracking-[0.03em] text-white">
                        Scale architecture
                      </p>
                    </div>
                    <div className="rounded-full border border-[#39FF14]/18 bg-[#39FF14]/8 px-3 py-1 text-sm font-medium uppercase tracking-[0.16em] text-[#39FF14]">
                      Active
                    </div>
                  </div>

                  <div className="mt-8 grid gap-4 sm:grid-cols-2">
                    <div className="rounded-3xl border border-white/10 bg-white/[0.03] p-5">
                      <p className="text-sm uppercase tracking-[0.18em] text-zinc-500">
                        Core engine
                      </p>
                      <div className="mt-4 space-y-2">
                        {quickFocusOptions.map((option) => (
                          <div
                            key={option}
                            className="rounded-2xl border border-white/8 bg-white/[0.03] px-3 py-2 text-sm font-semibold uppercase tracking-[0.12em] text-white"
                          >
                            {option}
                          </div>
                        ))}
                      </div>
                    </div>
                    <div className="rounded-3xl border border-white/10 bg-white/[0.03] p-5">
                      <p className="text-sm uppercase tracking-[0.18em] text-zinc-500">
                        Client type
                      </p>
                      <div className="mt-4 space-y-2">
                        {['Premium Brands', 'Scale Stage'].map((item) => (
                          <div
                            key={item}
                            className="rounded-2xl border border-white/8 bg-white/[0.03] px-3 py-2 text-sm font-semibold uppercase tracking-[0.12em] text-white"
                          >
                            {item}
                          </div>
                        ))}
                      </div>
                    </div>
                    <div className="rounded-3xl border border-white/10 bg-white/[0.03] p-5 sm:col-span-2">
                      <p className="text-sm uppercase tracking-[0.18em] text-zinc-500">
                        Performance pressure test
                      </p>
                      <div className="mt-5 space-y-5">
                        <MetricBar label="Retention loop" value="88%" delay={160} />
                        <MetricBar label="Offer clarity" value="79%" delay={280} />
                        <MetricBar label="Scaling readiness" value="92%" delay={400} />
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>
  )
}

export default Hero