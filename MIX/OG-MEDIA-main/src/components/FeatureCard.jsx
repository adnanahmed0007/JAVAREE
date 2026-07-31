function FeatureIcon({ icon }) {
  const sharedProps = {
    className: 'size-6',
    fill: 'none',
    stroke: 'currentColor',
    strokeWidth: '1.7',
    viewBox: '0 0 24 24',
  }

  if (icon === 'signal') {
    return (
      <svg {...sharedProps}>
        <path d="M4 18c2.3-2.7 4.9-4 8-4s5.7 1.3 8 4" />
        <path d="M7 14c1.4-1.6 3-2.4 5-2.4s3.6.8 5 2.4" />
        <path d="M10.2 10.1c.5-.5 1.1-.7 1.8-.7s1.3.2 1.8.7" />
        <path d="M12 18h.01" />
      </svg>
    )
  }

  if (icon === 'chart') {
    return (
      <svg {...sharedProps}>
        <path d="M4 19h16" />
        <path d="M7 15V9" />
        <path d="M12 15V5" />
        <path d="M17 15v-3" />
      </svg>
    )
  }

  if (icon === 'grid') {
    return (
      <svg {...sharedProps}>
        <rect x="4" y="4" width="6" height="6" rx="1.5" />
        <rect x="14" y="4" width="6" height="6" rx="1.5" />
        <rect x="4" y="14" width="6" height="6" rx="1.5" />
        <rect x="14" y="14" width="6" height="6" rx="1.5" />
      </svg>
    )
  }

  return (
    <svg {...sharedProps}>
      <path d="m12 3 1.7 5.3H19l-4.3 3.1 1.7 5.3-4.4-3.1-4.4 3.1 1.7-5.3L5 8.3h5.3L12 3Z" />
    </svg>
  )
}

function FeatureCard({ title, description, icon }) {
  return (
    <article className="group h-full rounded-[1.75rem] border border-white/10 bg-[#0b0b0b] p-7 shadow-[0_20px_70px_rgba(0,0,0,0.4)] transition duration-500 hover:-translate-y-2 hover:border-[#39FF14]/45 hover:shadow-[0_30px_90px_rgba(57,255,20,0.12)]">
      <div className="inline-flex rounded-2xl border border-[#39FF14]/20 bg-[#39FF14]/8 p-3 text-[#39FF14] transition duration-300 group-hover:scale-105">
        <FeatureIcon icon={icon} />
      </div>
      <h3 className="mt-6 font-display text-2xl font-semibold uppercase tracking-[0.03em] text-white">
        {title}
      </h3>
      <p className="mt-4 text-base leading-7 text-zinc-400">{description}</p>
    </article>
  )
}

export default FeatureCard
