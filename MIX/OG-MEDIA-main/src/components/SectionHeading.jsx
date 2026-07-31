import { motion as Motion } from 'framer-motion'

const containerVariants = {
  hidden: {},
  visible: {
    transition: {
      staggerChildren: 0.12,
    },
  },
}

const itemVariants = {
  hidden: { opacity: 0, y: 22 },
  visible: {
    opacity: 1,
    y: 0,
    transition: {
      duration: 0.65,
      ease: [0.22, 1, 0.36, 1],
    },
  },
}

function SectionHeading({
  eyebrow,
  title,
  description,
  align = 'left',
  theme = 'light',
}) {
  const alignment = align === 'center' ? 'mx-auto max-w-2xl text-center' : 'max-w-xl'
  const titleColor = theme === 'dark' ? 'text-white' : 'text-slate-950'
  const bodyColor = theme === 'dark' ? 'text-zinc-400' : 'text-slate-600'
  const eyebrowColor = theme === 'dark' ? 'text-[#39FF14]/85' : 'text-cyan-300/85'

  return (
    <Motion.div
      className={alignment}
      variants={containerVariants}
      initial="hidden"
      whileInView="visible"
      viewport={{ once: true, amount: 0.35 }}
    >
      <Motion.p
        variants={itemVariants}
        className={`text-sm font-semibold uppercase tracking-[0.28em] ${eyebrowColor}`}
      >
        {eyebrow}
      </Motion.p>
      <Motion.h2
        variants={itemVariants}
        className={`mt-4 font-display text-3xl font-semibold tracking-tight sm:text-4xl ${titleColor}`}
      >
        {title}
      </Motion.h2>
      <Motion.p
        variants={itemVariants}
        className={`mt-4 text-base leading-7 sm:text-lg ${bodyColor}`}
      >
        {description}
      </Motion.p>
    </Motion.div>
  )
}

export default SectionHeading
